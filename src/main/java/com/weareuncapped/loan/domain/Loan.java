package com.weareuncapped.loan.domain;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(value = 0, message = "amount cannot be negative")
    @NotNull(message = "Amount cannot be null")
    private BigDecimal amount;

    @Column (nullable = false)
    @Min(value = 0, message = "fee cannot be negative")
    @NotNull(message = "fee cannot be null")
    private BigDecimal fee;

    @Temporal(TemporalType.DATE)
    LocalDate startDate;

    @Temporal(TemporalType.DATE)
    LocalDate endDate;

    @Version
    private Integer version;

}
