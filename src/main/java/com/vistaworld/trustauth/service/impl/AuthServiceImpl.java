
package com.vistaworld.trustauth.service.impl;

import com.vistaworld.trustauth.entity.Account;
import com.vistaworld.trustauth.entity.Profile;
import com.vistaworld.trustauth.enums.AccountStatus;
import com.vistaworld.trustauth.exception.DataConflictException;
import com.vistaworld.trustauth.exception.DataNotFoundException;
import com.vistaworld.trustauth.helper.AccountHelper;
import com.vistaworld.trustauth.mapper.AuthMapper;
import com.vistaworld.trustauth.mapper.ProfileMapper;
import com.vistaworld.trustauth.repository.AuthRepository;
import com.vistaworld.trustauth.repository.ProfileRepository;
import com.vistaworld.trustauth.request.AccountLoginRequest;
import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import com.vistaworld.trustauth.service.AuthService;
import com.vistaworld.trustauth.utils.ApplicationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;
import java.util.UUID;

import static com.vistaworld.trustauth.constant.Constants.ErrorResponseConstants.*;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthMapper mapper;
    private final ProfileMapper profileMapper;
    private final AccountHelper helper;
    private final AuthRepository repository;
    private final ProfileRepository profileRepository;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public UUID create(CreateAccountProfileRequest request) {

        Account account = repository
                .findByUsernameIgnoreCase(request.getUsername())
                .orElse(null);

        if (account != null) {
            if (Objects.equals(account.getStatus(), AccountStatus.VERIFIED)) {
                throw new DataConflictException(
                        ACCOUNT_ALREADY_EXISTS_WITH_GIVEN_USERNAME
                );
            }

            helper.generateAndSendVarificationCode(account);
            return account.getId();
        }

        if (profileRepository.findByUsernameIgnoreCase(request.getUsername()).isPresent()) {
            throw new DataConflictException(
                    ACCOUNT_ALREADY_EXISTS_WITH_GIVEN_USERNAME
            );
        }

        account = mapper.mapRequestToEntity(request);
        repository.save(account);
        Profile profile = profileMapper.mapRequestToEntity(request, account);
        profileRepository.save(profile);
        helper.generateAndSendVarificationCode(account);
        return account.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UUID verify(UUID id, String code) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException(
                        ACCOUNT_NOT_FOUND
                ));

        if (Objects.equals(account.getStatus(), AccountStatus.VERIFIED)) {
            throw new DataConflictException(ACCOUNT_ALREADY_VERIFIED);
        }

        helper.verifyVerificationCode(account, code);
        account.setStatus(AccountStatus.VERIFIED);
        account.setUpdatedOn(ApplicationUtil.getCurrentDateTime());
        account.setUpdatedBy(ApplicationUtil.getLoggedInUserId());
        repository.save(account);
        return account.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UUID sendVfCode(UUID id) {

        Account account = repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException(ACCOUNT_NOT_FOUND));

        if (Objects.equals(account.getStatus(), AccountStatus.VERIFIED)) {
            throw new DataConflictException(ACCOUNT_ALREADY_VERIFIED);
        }

        helper.generateAndSendVarificationCode(account);
        return account.getId();
    }

    @Override
    public UUID uploadProfilePhoto(UUID id, MultipartFile file) {
        System.out.println("ID :" + id + "File Name : " + file.getOriginalFilename());
        return null;
    }


    @Override
    public void delete(UUID id, String all) {
        if (id != null) {
            Account account = repository.findById(id)
                    .orElseThrow(() -> new DataNotFoundException(ACCOUNT_NOT_FOUND));
            Profile profile = profileRepository.findByAccountId(account.getId())
                    .orElseThrow(() -> new DataNotFoundException(ACCOUNT_NOT_FOUND));
            repository.delete(account);
            profileRepository.delete(profile);
        } else if ("ALL".equalsIgnoreCase(all)) {
            repository.deleteAll();
            profileRepository.deleteAll();
        } else {
            throw new IllegalArgumentException("Please provide a valid account ID or ALL");
        }
    }

    @Override
    public String token(AccountLoginRequest request) {

        Account account = repository.findByUsernameIgnoreCase(request.getUsername())
                .orElseThrow(() -> new DataNotFoundException(ACCOUNT_NOT_FOUND));

        boolean verified;

        try {
            verified = ApplicationUtil.verifyHash(
                    request.getPassword(),
                    account.getPasswordSalt(),
                    account.getPasswordHash()
            );
        } catch (Exception e) {
            throw new RuntimeException("Password verification failed", e);
        }

        if (!verified) {
            throw new DataNotFoundException("Invalid username or password");
        }

        return helper.authenticate(account, request);
    }
}
