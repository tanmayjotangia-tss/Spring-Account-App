package com.tss.accountapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private int accountId;

    @Column(name = "account_number")
    private int accountNumber;

    @Column(name = "name",unique = true,nullable = false)
    private String accountHolderName;

    @Column(name = "balance")
    @PositiveOrZero
    private double balance;

    @Column(name = "email", unique = true)
    @Email
    private String accountHolderEmail;

    @Column(name = "contact_number")
    @Pattern(regexp = "^[0-9]{10}$")
    private String accountHolderContact;

    @Column(name="notification_type")
    private String notificationType;

    @Column(name = "account_creation_date",updatable = false)
    private LocalDate accountCreationDate;
}