package in.strikes.ExpenseTrackerAPI.dto.category;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CategoryResponseDTO {

    private Long id;

    private String name;

    private Long userId;

    private String userName;
}
