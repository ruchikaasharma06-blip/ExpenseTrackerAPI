package in.strikes.ExpenseTrackerAPI.mapper;

import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseResponseDTO;
import in.strikes.ExpenseTrackerAPI.entity.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.name", target = "userName")
    ExpenseResponseDTO toDTO(Expense expense);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "date", ignore = true)
    Expense toEntity(ExpenseRequestDTO dto);
}
