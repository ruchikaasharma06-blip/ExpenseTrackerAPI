package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseResponseDTO;
import in.strikes.ExpenseTrackerAPI.entity.Category;
import in.strikes.ExpenseTrackerAPI.entity.Expense;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.mapper.ExpenseMapper;
import in.strikes.ExpenseTrackerAPI.repository.CategoryRepository;
import in.strikes.ExpenseTrackerAPI.repository.ExpenseRepository;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    ExpenseRepository expenseRepository;

    @Mock
    CategoryRepository categoryRepository;

    @Mock
    ExpenseMapper expenseMapper;

    @InjectMocks
    ExpenseService expenseService;

    @Test
    void createExpenseShouldSaveAndReturnDto(){
        Expense expense = new Expense();

        ExpenseRequestDTO dto = new ExpenseRequestDTO();
        dto.setUserId(1L);
        dto.setCategoryId(1L);
        dto.setAmount(new BigDecimal("600"));
        dto.setDescription("Lunch");

        ExpenseResponseDTO responseDTO = new ExpenseResponseDTO();
        responseDTO.setAmount(new BigDecimal("600"));
        responseDTO.setDescription("Lunch");

        when(userRepository.findById(1L)).thenReturn(Optional.of(new User()));
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(new Category()));
        when(expenseMapper.toEntity(dto)).thenReturn(expense);
        when(expenseRepository.save(expense)).thenReturn(expense);
        when(expenseMapper.toDTO(expense)).thenReturn(responseDTO);

        ExpenseResponseDTO result = expenseService.createExpense(dto);
        assertEquals("Lunch",result.getDescription());
        verify(expenseRepository).save(expense);
    }
}
