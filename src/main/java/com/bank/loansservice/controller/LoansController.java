package com.bank.loansservice.controller;

import com.bank.loansservice.dto.LoanDto;
import com.bank.loansservice.dto.ResponseDto;
import com.bank.loansservice.service.ILoansService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
@Validated
public class LoansController {

    private final ILoansService iLoansService;

    @PostMapping
    public ResponseEntity<ResponseDto> createLoan(@Valid @RequestBody LoanDto loanDto) {
        iLoansService.createLoan(loanDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "Loan created successfully"));
    }

    @GetMapping
    public ResponseEntity<LoanDto> fetchLoanDetails(@RequestParam Long customerId) {
        LoanDto loanDto = iLoansService.fetchLoan(customerId);
        return ResponseEntity.status(HttpStatus.OK).body(loanDto);
    }

    @PutMapping
    public ResponseEntity<ResponseDto> updateLoanDetails(@Valid @RequestBody LoanDto loanDto) {
        boolean isUpdated = iLoansService.updateLoan(loanDto);
        if (isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Loan updated successfully"));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto("417", "Update operation failed. Please try again or contact dev team"));
        }
    }

    @DeleteMapping
    public ResponseEntity<ResponseDto> deleteLoanDetails(@RequestParam Long customerId) {
        boolean isDeleted = iLoansService.deleteLoan(customerId);
        if (isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Loan deleted successfully"));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto("417", "Delete operation failed. Please try again or contact dev team"));
        }
    }
}
