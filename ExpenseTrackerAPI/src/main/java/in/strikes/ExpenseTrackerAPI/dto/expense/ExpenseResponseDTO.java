package in.strikes.ExpenseTrackerAPI.dto.expense;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ExpenseResponseDTO {

    private Long id;

    private Long categoryId;

    private String categoryName;

    private Long userId;

    private String userName;

    private String description;

    private BigDecimal amount;

}
