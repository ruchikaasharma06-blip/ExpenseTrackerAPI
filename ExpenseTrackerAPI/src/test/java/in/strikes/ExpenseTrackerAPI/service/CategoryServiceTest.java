package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.category.CategoryRequestDTO;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.DuplicateResourceException;
import in.strikes.ExpenseTrackerAPI.repository.CategoryRepository;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    CategoryRepository categoryRepository;

    @Mock
    UserRepository userRepository;

    @InjectMocks
    CategoryService categoryService;


    @Test
    void creatingDuplicateCategoryForSameUserThrowsException(){
        User user = new User();

        CategoryRequestDTO dto = new CategoryRequestDTO();
        dto.setName("Food");
        dto.setUserId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.existsById(1L)).thenReturn(true);
        when(categoryRepository.existsByNameIgnoreCaseAndUserId("Food",1L)).thenReturn(true);

        assertThrows(DuplicateResourceException.class
                ,() -> categoryService.createCategory(dto));
    }
}
