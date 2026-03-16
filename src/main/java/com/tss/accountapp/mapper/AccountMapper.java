package com.tss.accountapp.mapper;

import com.tss.accountapp.dto.request.AccountRequestDto;
import com.tss.accountapp.dto.response.AccountResponseDto;
import com.tss.accountapp.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(source = "accountHolderName", target = "name")
    @Mapping(source = "accountHolderEmail", target = "email")
    @Mapping(source = "accountHolderContact", target = "mobileNumber")
    AccountResponseDto toDto(Account account);

    Account toEntity(AccountRequestDto dto);
}