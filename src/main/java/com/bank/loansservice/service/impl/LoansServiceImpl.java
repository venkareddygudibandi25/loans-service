package com.bank.loansservice.service.impl;

import com.bank.loansservice.dto.LoanDto;
import com.bank.loansservice.entity.Loan;
import com.bank.loansservice.exception.LoanAlreadyExistsException;
import com.bank.loansservice.exception.ResourceNotFoundException;
import com.bank.loansservice.repository.LoanRepository;
import com.bank.loansservice.service.ILoansService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoansServiceImpl implements ILoansService {

    private final LoanRepository loanRepository;

    @Override
    public void createLoan(LoanDto loanDto) {
        Optional<Loan> optionalLoan = loanRepository.findByCustomerId(loanDto.getCustomerId());
        if (optionalLoan.isPresent()) {
            throw new LoanAlreadyExistsException("Loan already registered with given customerId " + loanDto.getCustomerId());
        }
        Optional<Loan> optionalLoanByNumber = loanRepository.findByLoanNumber(loanDto.getLoanNumber());
        if (optionalLoanByNumber.isPresent()) {
            throw new LoanAlreadyExistsException("Loan already registered with given loanNumber " + loanDto.getLoanNumber());
        }
        Loan loan = mapToLoan(loanDto, new Loan());
        loanRepository.save(loan);
    }

    @Override
    public LoanDto fetchLoan(Long customerId) {
        Loan loan = loanRepository.findByCustomerId(customerId).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "customerId", customerId.toString())
        );
        return mapToLoanDto(loan, new LoanDto());
    }

    @Override
    public boolean updateLoan(LoanDto loanDto) {
        boolean isUpdated = false;
        if (loanDto.getLoanNumber() != null) {
            Loan loan = loanRepository.findByLoanNumber(loanDto.getLoanNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Loan", "LoanNumber", loanDto.getLoanNumber())
            );
            mapToLoan(loanDto, loan);
            loanRepository.save(loan);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    @Transactional
    public boolean deleteLoan(Long customerId) {
        Loan loan = loanRepository.findByCustomerId(customerId).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "customerId", customerId.toString())
        );
        loanRepository.deleteByCustomerId(loan.getCustomerId());
        return true;
    }

    private Loan mapToLoan(LoanDto loanDto, Loan loan) {
        loan.setCustomerId(loanDto.getCustomerId());
        loan.setLoanNumber(loanDto.getLoanNumber());
        loan.setLoanType(loanDto.getLoanType());
        loan.setTotalLoan(loanDto.getTotalLoan());
        loan.setAmountPaid(loanDto.getAmountPaid());
        loan.setOutstandingAmount(loanDto.getOutstandingAmount());
        return loan;
    }

    private LoanDto mapToLoanDto(Loan loan, LoanDto loanDto) {
        loanDto.setCustomerId(loan.getCustomerId());
        loanDto.setLoanNumber(loan.getLoanNumber());
        loanDto.setLoanType(loan.getLoanType());
        loanDto.setTotalLoan(loan.getTotalLoan());
        loanDto.setAmountPaid(loan.getAmountPaid());
        loanDto.setOutstandingAmount(loan.getOutstandingAmount());
        return loanDto;
    }
}
