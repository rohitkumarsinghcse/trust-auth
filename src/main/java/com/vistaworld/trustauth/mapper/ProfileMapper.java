package com.vistaworld.trustauth.mapper;

import com.vistaworld.trustauth.entity.Account;
import com.vistaworld.trustauth.entity.Profile;
import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProfileMapper {

    ProfileMapper INSTANCE = Mappers.getMapper(ProfileMapper.class);

    @Mapping(target = "username", source = "request.username")
    @Mapping(target = "isActive", source = "request.isActive")
    @Mapping(target = "accountId", source = "account.id")
    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    Profile mapRequestToEntity(CreateAccountProfileRequest request, Account account);
}
