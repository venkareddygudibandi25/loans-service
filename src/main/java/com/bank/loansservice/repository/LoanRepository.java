package com.bank.loansservice.repository;

import com.bank.loansservice.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByCustomerId(Long customerId);
    Optional<Loan> findByLoanNumber(String loanNumber);
    void deleteByCustomerId(Long customerId);
}
