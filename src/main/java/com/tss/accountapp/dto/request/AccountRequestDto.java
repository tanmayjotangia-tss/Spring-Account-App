package com.tss.accountapp.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequestDto {

    @NotBlank
    private String accountHolderName;
    @NotNull
    @PositiveOrZero(message = "Balance can not be negative")
    private double balance;
    @Email(message = "Invalid email format")
    private String accountHolderEmail;
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
    private String accountHolderContact;
    @NotBlank(message = "Notification type is required")
    private String notificationType;
}
