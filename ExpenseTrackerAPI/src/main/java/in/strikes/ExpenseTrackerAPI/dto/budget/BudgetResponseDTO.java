package in.strikes.ExpenseTrackerAPI.dto.budget;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BudgetResponseDTO {

    private Long id;

    private Long userId;

    private String userName;

    private Long categoryId;

    private String categoryName;

    private BigDecimal monthlyLimit;

}
