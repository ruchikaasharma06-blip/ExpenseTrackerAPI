package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.user.UpdateUserRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UpdateUserResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UserRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.user.UserResponseDTO;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.DuplicateResourceException;
import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO createUser(UserRequestDTO requestDTO){

        User user = mapToEntity(requestDTO);

        if (userRepository.existsByEmail(user.getEmail())){
            throw new DuplicateResourceException("Email already registered");
        }

        user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
        User savedUser = userRepository.save(user);
        return mapToDto(savedUser);
    }

    public UserResponseDTO getUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + id + " does not exists"));

        return mapToDto(user);
    }

    public List<UserResponseDTO> getAllUsers(){
        List<User> userList = userRepository.findAll();

        return userList.stream().map(this::mapToDto).toList();
    }

    public UpdateUserResponseDTO updateUser(Long id, UpdateUserRequestDTO requestDTO){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("User not found"));

        if (!user.getEmail().equalsIgnoreCase(requestDTO.getEmail())
                && userRepository.existsByEmail(requestDTO.getEmail())){
            throw new DuplicateResourceException("Email already registered");
        }

        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());
        User saveUser = userRepository.save(user);

        return mapToUpdateDto(saveUser);
    }

    public void deleteUser(Long id){
         userRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + "not found"));

        userRepository.deleteById(id);
    }

    public User mapToEntity(UserRequestDTO userRequestDTO){
        User user = new User();

        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPassword(userRequestDTO.getPassword());

        return user;
    }

    public UserResponseDTO mapToDto(User user){
        UserResponseDTO responseDTO = new UserResponseDTO();

        responseDTO.setId(user.getId());
        responseDTO.setName(user.getName());
        responseDTO.setEmail(user.getEmail());

        return responseDTO;
    }

    public UpdateUserResponseDTO mapToUpdateDto(User user){
        UpdateUserResponseDTO responseDTO = new UpdateUserResponseDTO();

        responseDTO.setId(user.getId());
        responseDTO.setName(user.getName());
        responseDTO.setEmail(user.getEmail());
        responseDTO.setUpdateAt(LocalDateTime.now());
        responseDTO.setMessage("User updated successfully");

        return responseDTO;
    }
}
