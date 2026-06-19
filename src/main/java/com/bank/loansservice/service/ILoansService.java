package com.bank.loansservice.service;

import com.bank.loansservice.dto.LoanDto;

public interface ILoansService {

    /**
     * @param loanDto - LoanDto Object
     */
    void createLoan(LoanDto loanDto);

    /**
     * @param customerId - Long Input
     * @return Loan Details based on customerId
     */
    LoanDto fetchLoan(Long customerId);

    /**
     * @param loanDto - LoanDto Object
     * @return boolean indicating if the update of Loan details is successful or not
     */
    boolean updateLoan(LoanDto loanDto);

    /**
     * @param customerId - Long Input
     * @return boolean indicating if the delete of Loan details is successful or not
     */
    boolean deleteLoan(Long customerId);
}
