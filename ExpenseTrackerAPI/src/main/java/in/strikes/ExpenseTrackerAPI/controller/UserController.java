package in.strikes.ExpenseTrackerAPI.controller;

import in.strikes.ExpenseTrackerAPI.dto.user.UpdateUserRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UpdateUserResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UserRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UserResponseDTO;
import in.strikes.ExpenseTrackerAPI.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO){
    UserResponseDTO createdUser = userService.createUser(userRequestDTO);

    return ResponseEntity
            .status(HttpStatus.CREATED).body(createdUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id){
        UserResponseDTO userResponseDTO = userService.getUser(id);

        return ResponseEntity.ok(userResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUser(){

        List<UserResponseDTO> userResponseDTOList = userService.getAllUsers();

        return ResponseEntity.ok(userResponseDTOList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateUserResponseDTO> updateUser
            (@PathVariable Long id, @Valid @RequestBody UpdateUserRequestDTO requestDTO){

        UpdateUserResponseDTO responseDTO = userService.updateUser(id, requestDTO);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserResponseDTO> deleteUser(@PathVariable Long id){

        userService.deleteUser(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
