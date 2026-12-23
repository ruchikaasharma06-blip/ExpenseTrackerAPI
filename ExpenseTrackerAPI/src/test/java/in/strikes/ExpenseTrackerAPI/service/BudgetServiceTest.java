package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetResponseDTO;
import in.strikes.ExpenseTrackerAPI.entity.Budget;
import in.strikes.ExpenseTrackerAPI.entity.Category;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.DuplicateResourceException;
import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.mapper.BudgetMapper;
import in.strikes.ExpenseTrackerAPI.repository.BudgetRepository;
import in.strikes.ExpenseTrackerAPI.repository.CategoryRepository;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BudgetServiceTest {

    @Mock
    BudgetRepository budgetRepository;

    @Mock
    UserRepository userRepository;

    @Mock
    BudgetMapper budgetMapper;

    @Mock
    CategoryRepository categoryRepository;

    @InjectMocks
    BudgetService budgetService;

    @Test
    void duplicateBudgetShouldThrowException(){
        BudgetRequestDTO dto = new BudgetRequestDTO();
        dto.setUserId(1L);
        dto.setCategoryId(1L);
        dto.setMonthlyLimit(new BigDecimal("500"));

        when(budgetRepository.existsByUserIdAndCategoryId(1L,1L)).thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> budgetService.createBudget(dto));
    }

    @Test
    void userIdNotFoundShouldThrowAnException(){
        BudgetRequestDTO dto = new BudgetRequestDTO();
        dto.setUserId(9L);
        dto.setCategoryId(1L);
        dto.setMonthlyLimit(new BigDecimal("2222"));

        when(budgetRepository.existsByUserIdAndCategoryId(9L,1L)).thenReturn(false);
        when(userRepository.findById(9L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> budgetService.createBudget(dto));
    }

    @Test
    void createBudgetShouldSaveAndReturnDto(){
        BudgetRequestDTO dto = new BudgetRequestDTO();
        dto.setUserId(1L);
        dto.setCategoryId(1L);
        dto.setMonthlyLimit(new BigDecimal("4000"));

        Budget budget = new Budget();
        User user = new User();
        Category category = new Category();

        BudgetResponseDTO responseDTO = new BudgetResponseDTO();
        responseDTO.setMonthlyLimit(new BigDecimal("4000"));

        when(budgetMapper.toEntity(dto)).thenReturn(budget);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(budgetRepository.save(budget)).thenReturn(budget);
        when(budgetMapper.toDTO(budget)).thenReturn(responseDTO);

        BudgetResponseDTO result = budgetService.createBudget(dto);
        assertEquals(new BigDecimal("4000"), result.getMonthlyLimit());
        verify(budgetRepository).save(budget);

    }


}
