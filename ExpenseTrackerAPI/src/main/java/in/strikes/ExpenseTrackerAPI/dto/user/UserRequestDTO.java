package in.strikes.ExpenseTrackerAPI.dto.user;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDTO {

    @NotBlank(message = "User name is required")
    private String name;

    @Column(unique = true,nullable = false)
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 8,message = "Password must be at least 8 characters")
    private String password;


}
