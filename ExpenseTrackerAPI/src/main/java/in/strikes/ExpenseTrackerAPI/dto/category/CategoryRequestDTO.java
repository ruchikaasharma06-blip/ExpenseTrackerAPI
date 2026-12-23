package in.strikes.ExpenseTrackerAPI.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequestDTO {

    @NotBlank(message = "Category name must not be blank")
    public String name;

    @NotNull(message = "User id is required")
    @Positive(message = "User id must be greater than 0")
    private Long userId;
}
