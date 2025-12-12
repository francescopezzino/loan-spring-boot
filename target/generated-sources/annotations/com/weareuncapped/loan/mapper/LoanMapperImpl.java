package com.weareuncapped.loan.mapper;

import com.weareuncapped.loan.domain.Loan;
import com.weareuncapped.loan.model.LoanDTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-12T23:00:16+0100",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25 (Oracle Corporation)"
)
@Component
public class LoanMapperImpl implements LoanMapper {

    @Override
    public LoanDTO toLoanDto(Loan entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        BigDecimal amount = null;
        BigDecimal fee = null;
        LocalDate startDate = null;
        LocalDate endDate = null;

        id = entity.getId();
        amount = entity.getAmount();
        fee = entity.getFee();
        startDate = entity.getStartDate();
        endDate = entity.getEndDate();

        LoanDTO loanDTO = new LoanDTO( id, amount, fee, startDate, endDate );

        return loanDTO;
    }

    @Override
    public Loan toLoanEntity(LoanDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Loan loan = new Loan();

        loan.setId( dto.id() );
        loan.setAmount( dto.amount() );
        loan.setFee( dto.fee() );
        loan.setStartDate( dto.startDate() );
        loan.setEndDate( dto.endDate() );

        return loan;
    }

    @Override
    public void updateLoanFromDto(LoanDTO partialProductDto, Loan existingProduct) {
        if ( partialProductDto == null ) {
            return;
        }

        if ( partialProductDto.id() != null ) {
            existingProduct.setId( partialProductDto.id() );
        }
        if ( partialProductDto.amount() != null ) {
            existingProduct.setAmount( partialProductDto.amount() );
        }
        if ( partialProductDto.fee() != null ) {
            existingProduct.setFee( partialProductDto.fee() );
        }
        if ( partialProductDto.startDate() != null ) {
            existingProduct.setStartDate( partialProductDto.startDate() );
        }
        if ( partialProductDto.endDate() != null ) {
            existingProduct.setEndDate( partialProductDto.endDate() );
        }
    }
}
