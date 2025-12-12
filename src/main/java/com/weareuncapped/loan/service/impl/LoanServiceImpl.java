package com.weareuncapped.loan.service.impl;

import com.weareuncapped.loan.domain.Loan;
import com.weareuncapped.loan.mapper.LoanMapper;
import com.weareuncapped.loan.model.LoanDTO;
import com.weareuncapped.loan.repos.LoanRepository;
import com.weareuncapped.loan.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final LoanMapper loanMapper;

    @Override
    @Transactional
    public Optional<LoanDTO> createLoan(LoanDTO loanDTO) {
        Loan loan = loanMapper.toLoanEntity(loanDTO);
        loanRepository.save(loan);
        return Optional.ofNullable(loan).map(loanMapper::toLoanDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LoanDTO> getLoanById(Long id) {
        Optional<Loan> loanOptional = loanRepository.findById(id);
        if (loanOptional.isPresent()) {
            return Optional.ofNullable(loanOptional.get()).map(loanMapper::toLoanDto);
        }
        return Optional.empty();
    }

    @Override
    public boolean loanExists(Long id) {
        return loanRepository.existsById(id);
    }

    @Override
    @Transactional
    public Optional<LoanDTO> updateLoan(Long loanId, LoanDTO loanDTO) {
            Optional<Loan> loanOptional= loanRepository.findById(loanId);
            if (loanOptional.isPresent()) {

                Loan loan = loanOptional.get();
                loanMapper.updateLoanFromDto(loanDTO, loan);
                loanRepository.save(loan);
            return Optional.of(loanMapper.toLoanDto(loan));
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public boolean closeLoan(Long id) {
        Optional<Loan> loanOptional = loanRepository.findById(id);
        if (loanOptional.isPresent()) {
                Loan loan = loanOptional.get();
                loanRepository.delete(loan);
                return true;
        }
        return false;
    }
}
