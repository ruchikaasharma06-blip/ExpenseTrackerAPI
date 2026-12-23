package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.expense.UpdateExpenseRequestDTO;
import in.strikes.ExpenseTrackerAPI.entity.Category;
import in.strikes.ExpenseTrackerAPI.entity.Expense;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.mapper.ExpenseMapper;
import in.strikes.ExpenseTrackerAPI.repository.CategoryRepository;
import in.strikes.ExpenseTrackerAPI.repository.ExpenseRepository;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final ExpenseMapper expenseMapper;
    public ExpenseService(ExpenseRepository expenseRepository,
                          CategoryRepository categoryRepository,
                          UserRepository userRepository,
                          ExpenseMapper expenseMapper) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.expenseMapper = expenseMapper;
    }

    public ExpenseResponseDTO createExpense(ExpenseRequestDTO requestDTO){
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("USER NOT FOUND"));

        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("CATEGORY NOT FOUND"));

        Expense expense = expenseMapper.toEntity(requestDTO);
        expense.setUser(user);
        expense.setCategory(category);
        expense.setDate(LocalDate.now());

        Expense savedExpense = expenseRepository.save(expense);
        return expenseMapper.toDTO(savedExpense);
    }

    public ExpenseResponseDTO getExpense(Long id){
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EXPENSE NOT FOUND"));

        return expenseMapper.toDTO(expense);
    }

    public List<ExpenseResponseDTO> getAllExpense(){
        List<Expense> expenseList = expenseRepository.findAll();

        return expenseList.stream().map(expenseMapper :: toDTO).toList();
    }

    public void deleteExpense(Long id){
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EXPENSE NOT FOUND"));

        expenseRepository.delete(expense);
    }

    public ExpenseResponseDTO updateExpense(Long id, UpdateExpenseRequestDTO requestDTO){
        Expense expenseToUpdate = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EXPENSE NOT FOUND"));

        expenseToUpdate.setAmount(requestDTO.getAmount());
        expenseToUpdate.setDescription(requestDTO.getDescription());

        Expense save = expenseRepository.save(expenseToUpdate);
        return expenseMapper.toDTO(save);
    }


}
