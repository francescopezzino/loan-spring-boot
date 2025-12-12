package com.weareuncapped.loan.service;

import com.weareuncapped.loan.domain.Loan;
import com.weareuncapped.loan.model.LoanDTO;
import jakarta.validation.Valid;

import java.util.Optional;

public interface LoanService {

    Optional<LoanDTO> createLoan(@Valid LoanDTO loanDTO);

    Optional<LoanDTO> getLoanById(Long id);

    boolean loanExists(Long id);

    Optional<LoanDTO> updateLoan(Long loanId, LoanDTO loanDTO);

    boolean closeLoan(Long id);

}
