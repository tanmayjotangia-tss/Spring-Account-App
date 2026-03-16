package com.tss.accountapp.dto.page;

import com.tss.accountapp.dto.response.AccountResponseDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountPageDto {

    private List<AccountResponseDto> accounts;
    private int numberOfElements;
    private long totalElements;
    private int totalPages;
    private boolean lastPage;
}
