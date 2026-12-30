package com.vistaworld.trustauth.mapper;

import com.vistaworld.trustauth.entity.Account;
import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import com.vistaworld.trustauth.utils.ApplicationUtil;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthMapper {

    AuthMapper INSTANCE = Mappers.getMapper(AuthMapper.class);

    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "passwordSalt", ignore = true)
    @Mapping(target = "status", constant = "UN_VERIFIED")
    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    Account mapRequestToEntity(CreateAccountProfileRequest request);

    @AfterMapping
    default void hashPassword(@MappingTarget Account account, CreateAccountProfileRequest request) {

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            return;
        }
        account.setCreatedOn(ApplicationUtil.getCurrentDateTime());
        account.setUpdatedOn(ApplicationUtil.getCurrentDateTime());
//        account.setCreatedBy(ApplicationUtil.getLoggedInUserId());
//        account.setUpdatedBy(ApplicationUtil.getLoggedInUserId());

        String salt = ApplicationUtil.generateSalt();
        try {
            String passwordHash = ApplicationUtil.generateHash(request.getPassword(), salt);
            account.setPasswordSalt(salt);
            account.setPasswordHash(passwordHash);

        } catch (Exception e) {
            throw new IllegalStateException("Failed to generate password hash", e);
        }
    }
}