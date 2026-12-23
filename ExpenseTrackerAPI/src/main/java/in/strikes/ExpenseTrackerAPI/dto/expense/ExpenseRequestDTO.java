package in.strikes.ExpenseTrackerAPI.dto.expense;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ExpenseRequestDTO {

    @NotNull(message = "Category id is required")
    @Positive(message = "Category id must be greater than 0")
    private Long categoryId;

    @NotNull(message = "User id is required")
    @Positive(message = "User id must be greater than 0")
    private Long userId;

    @NotBlank(message = "description must not be blank")
    private String description;

    @NotNull(message = "amount must not be null")
    @PositiveOrZero(message = "amount must be positive")
    private BigDecimal amount;
}
