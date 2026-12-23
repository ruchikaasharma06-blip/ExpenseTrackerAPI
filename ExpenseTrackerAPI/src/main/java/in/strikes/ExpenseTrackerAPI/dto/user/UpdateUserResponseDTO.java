package in.strikes.ExpenseTrackerAPI.dto.user;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateUserResponseDTO {

    private Long id;

    private String name;

    private String email;

    private LocalDateTime updateAt;

    private String message;
}
