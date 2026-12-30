package com.vistaworld.trustauth.helper;

import com.vistaworld.trustauth.entity.Account;
import com.vistaworld.trustauth.exception.DataConflictException;
import com.vistaworld.trustauth.request.AccountLoginRequest;
import com.vistaworld.trustauth.security.jwt.JwtService;
import com.vistaworld.trustauth.security.model.UserPrincipal;
import com.vistaworld.trustauth.utils.ApplicationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Objects;

import static com.vistaworld.trustauth.constant.Constants.ApplicationConstants.VERIFICATION_CODE_KEY;
import static com.vistaworld.trustauth.constant.Constants.ErrorResponseConstants.INVALID_OR_EXPIRED_VERIFICATION_CODE;

@Component
@RequiredArgsConstructor
public class AccountHelper {

    private final RedisHelper redisHelper;
    private final EmailHelper emailHelper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public void generateAndSendVarificationCode(Account account) {

        String verificationCode = ApplicationUtil.generateCode(8);
        String redisKey = account.getUsername() + VERIFICATION_CODE_KEY;

        redisHelper.save(redisKey, verificationCode, Duration.ofMinutes(10));

        try {
            String emailTemplate = ApplicationUtil.loadEmailTemplate("verification.html")
                    .replace("{{verificationCode}}", verificationCode);

            emailHelper.sendEmail(
                    new String[]{account.getUsername()},
                    null,
                    null,
                    "TrustAuth - Account Verification",
                    null,
                    emailTemplate
            );
        } catch (Exception e) {
            redisHelper.delete(redisKey);
            throw new IllegalStateException("Failed to send verification email", e);
        }
    }

    public void verifyVerificationCode(Account account, String code) {

        String redisKey = account.getUsername() + VERIFICATION_CODE_KEY;
        String storedCode = redisHelper.get(redisKey);

        if (!Objects.equals(storedCode, code)) {
            throw new DataConflictException(
                    INVALID_OR_EXPIRED_VERIFICATION_CODE
            );
        }

        redisHelper.delete(redisKey);

        try {
            emailHelper.sendEmail(
                    new String[]{account.getUsername()},
                    null,
                    null,
                    "TrustAuth - Account Verified",
                    null,
                    ApplicationUtil.loadEmailTemplate("verified.html")
            );
        } catch (Exception e) {
            throw new IllegalStateException("Failed to send account verified email", e);
        }
    }

    public String authenticate(Account account, AccountLoginRequest request) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        UserPrincipal principal =
                (UserPrincipal) authentication.getPrincipal();

       return jwtService.generateToken(
                principal.getId(),
                principal.getUsername(),
                principal.getType()
        );
    }
}