package com.bank.loansservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class LoanDto {

    @NotNull(message = "Customer ID cannot be null")
    private Long customerId;

    @NotEmpty(message = "Loan Number cannot be empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "LoanNumber must be 12 digits")
    private String loanNumber;

    @NotEmpty(message = "Loan Type cannot be empty")
    private String loanType;

    @PositiveOrZero(message = "Total Loan limit should be equal or greater than zero")
    private int totalLoan;

    @PositiveOrZero(message = "Amount paid should be equal or greater than zero")
    private int amountPaid;

    @PositiveOrZero(message = "Outstanding amount should be equal or greater than zero")
    private int outstandingAmount;
}
