package in.strikes.ExpenseTrackerAPI.dto.budget;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BudgetRequestDTO {

    @NotNull(message = "User Id is required")
    @Positive(message = "User id must be greater than 0")
    private Long userId;

    @NotNull(message = "Category id is required")
    @Positive(message = "Category id must be greater than 0")
    private Long categoryId;

    @NotNull(message = "limit is required")
    @Positive(message = "Monthly limit must be greater than 0")
    private BigDecimal monthlyLimit;
}
