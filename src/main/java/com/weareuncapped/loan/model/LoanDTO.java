package com.weareuncapped.loan.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LoanDTO(Long id, BigDecimal amount, BigDecimal fee, @Valid LocalDate startDate, @Valid LocalDate endDate) {
}
