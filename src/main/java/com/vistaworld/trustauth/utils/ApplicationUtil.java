package com.vistaworld.trustauth.utils;

import com.vistaworld.trustauth.security.model.UserPrincipal;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Base64;
import java.util.UUID;

import static com.vistaworld.trustauth.constant.Constants.ApplicationConstants.*;

public final class ApplicationUtil {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private ApplicationUtil() {
        throw new AssertionError();
    }

    public static String generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        SECURE_RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    public static String generateHash(String password, String salt) throws Exception {
        byte[] saltBytes = Base64.getDecoder().decode(salt);
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, ITERATIONS, KEY_LENGTH);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            byte[] hash = factory.generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } finally {
            spec.clearPassword();
        }
    }

    public static boolean verifyHash(String password, String salt, String storedHash) throws Exception {
        String newHash = generateHash(password, salt);
        byte[] newHashBytes = Base64.getDecoder().decode(newHash);
        byte[] storedHashBytes = Base64.getDecoder().decode(storedHash);
        return MessageDigest.isEqual(newHashBytes, storedHashBytes);
    }

    public static ZonedDateTime getCurrentDateTime() {
        return ZonedDateTime.now(ZoneId.systemDefault());
    }

    public static UUID getLoggedInUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            throw new IllegalStateException("No authenticated user found");
        }
        return principal.getId();
    }

    public static String generateCode(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Code length must be greater than zero");
        }
        StringBuilder code = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            code.append(SECURE_RANDOM.nextInt(10));
        }
        return code.toString();
    }


    public static String loadEmailTemplate(String fileName) {
        try {
            ClassPathResource resource =
                    new ClassPathResource("templates/email/" + fileName);

            try (var inputStream = resource.getInputStream()) {
                return new String(
                        inputStream.readAllBytes(),
                        StandardCharsets.UTF_8
                );
            }

        } catch (IOException e) {
            throw new IllegalStateException("Failed to load email template", e);
        }
    }
}