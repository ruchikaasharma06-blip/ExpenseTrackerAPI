package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.user.UpdateUserRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UpdateUserResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UserRequestDTO;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.DuplicateResourceException;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock UserRepository userRepository;

    @InjectMocks UserService userService;

    @Test
    void updatingUserWithUnchangedEmailShouldSucceed(){

        User user = new User();
        user.setId(1L);
        user.setName("name");
        user.setEmail("alice@gmail");

        UpdateUserRequestDTO dto = new UpdateUserRequestDTO();
        dto.setName("alice");
        dto.setEmail("alice@gmail");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        UpdateUserResponseDTO responseDTO = userService.updateUser(1L,dto);

        assertEquals("alice",responseDTO.getName());
        verify(userRepository, never()).existsByEmail(any());
    }

    @Test
    void updatingToAnotherUsersEmailShouldThrowException(){
        User user = new User();
        user.setEmail("alice@gmail");

        UpdateUserRequestDTO dto = new UpdateUserRequestDTO();
        dto.setName("alice");
        dto.setEmail("bob@gmail");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.existsByEmail("bob@gmail")).thenReturn(true);

        assertThrows(DuplicateResourceException.class
                ,() -> userService.updateUser(1L,dto) );
    }

    @Test
    void creatingWithAnExistingEmailThrowsException(){
        User user = new User();
        user.setEmail("googoo@email");

        UserRequestDTO dto = new UserRequestDTO();
        dto.setEmail("dolls@email");

        when(userRepository.existsByEmail("dolls@email")).thenReturn(true);

        assertThrows(DuplicateResourceException.class
                ,() -> userService.createUser(dto));
    }
}
