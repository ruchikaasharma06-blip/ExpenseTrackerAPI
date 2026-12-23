package in.strikes.ExpenseTrackerAPI.mapper;

import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetResponseDTO;
import in.strikes.ExpenseTrackerAPI.entity.Budget;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BudgetMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "user.name", target = "userName")
    @Mapping(source = "category.name", target = "categoryName")
    BudgetResponseDTO toDTO(Budget budget);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "category", ignore = true)
    Budget toEntity(BudgetRequestDTO dto);
}
