package com.weareuncapped.loan.mapper;

import com.weareuncapped.loan.domain.Loan;
import com.weareuncapped.loan.model.LoanDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LoanMapper {

    LoanDTO toLoanDto(Loan entity);

    @Mapping(target = "version", ignore = true)
    Loan toLoanEntity(LoanDTO dto);

    /**
     * Updates the target Product entity with non-null properties from the source Product DTO.
     * Properties in the DTO that are null will be ignored in the target entity.
     *
     * @param partialProductDto The DTO containing partial update data.
     * @param existingProduct The existing entity loaded from the database.
     */
    void updateLoanFromDto(LoanDTO partialProductDto, @MappingTarget Loan existingProduct);
}
