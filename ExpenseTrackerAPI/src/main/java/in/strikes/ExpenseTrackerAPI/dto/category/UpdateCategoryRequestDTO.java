package in.strikes.ExpenseTrackerAPI.dto.category;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCategoryRequestDTO {

    @NotBlank(message = "Name must not be blank")
    public String name;
}
