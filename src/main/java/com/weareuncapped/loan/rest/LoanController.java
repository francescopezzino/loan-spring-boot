package com.weareuncapped.loan.rest;

import com.weareuncapped.loan.model.LoanDTO;
import com.weareuncapped.loan.repos.LoanRepository;
import com.weareuncapped.loan.service.impl.LoanServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/loans")
public class LoanController {

    private final LoanServiceImpl loanService;
    private final LoanRepository loanRepository;

    @GetMapping("/{loanId}")
    public ResponseEntity<LoanDTO> getLoan(@PathVariable Long loanId) {
        Optional<LoanDTO> loanOptional = loanService.getLoanById(loanId);
        if (loanOptional.isPresent()) {
            LoanDTO loanDTO = loanOptional.get();
            return ResponseEntity.ok(loanDTO);
        }
        throw new UnsupportedOperationException("Wrong or not existent loanId, please try again");
    }

    @PostMapping
    public ResponseEntity<LoanDTO> createLoan(@Valid @RequestBody LoanDTO request) {
        Optional<LoanDTO> loanDTOOptional = loanService.createLoan(request);
        if (loanDTOOptional.isPresent()) {

            URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(loanDTOOptional.get().id())
                    .toUri();
            return ResponseEntity.created(location).body(loanDTOOptional.get());
        }
        throw new UnsupportedOperationException("Some errors occurred, cannot create loan");
    }

    @PatchMapping("/{loanId}")
    public ResponseEntity<LoanDTO> updateLoan(@PathVariable Long loanId, @Valid @RequestBody LoanDTO partialLoanDTO) {
        if (!loanService.loanExists(loanId)) {
            return ResponseEntity.notFound().build();
        }
        Optional<LoanDTO> loanDTOOptional = loanService.updateLoan(loanId, partialLoanDTO);
        return ResponseEntity.ok(loanDTOOptional.get());
    }

    @PostMapping("/DeleteLoan/{loanId}")
    public ResponseEntity<Void> closeLoan(@PathVariable Long loanId) {
        boolean loanClose = loanService.closeLoan(loanId);
        if (loanClose) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
