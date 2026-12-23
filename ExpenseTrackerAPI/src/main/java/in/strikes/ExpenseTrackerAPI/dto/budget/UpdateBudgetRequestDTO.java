package in.strikes.ExpenseTrackerAPI.dto.budget;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateBudgetRequestDTO {

    @NotNull(message = "limit is required")
    @Positive(message = "Monthly limit must be greater than 0")
    private BigDecimal monthlyLimit;

}
