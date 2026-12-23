package in.strikes.ExpenseTrackerAPI.dto.expense;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateExpenseRequestDTO {

    @NotNull(message = "amount must not be null")
    @PositiveOrZero(message = "amount must be positive")
    private BigDecimal amount;

    @NotBlank(message = "description must not be blank")
    private String description;
}
