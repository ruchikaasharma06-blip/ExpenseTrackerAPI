package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.UpdateBudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.entity.Budget;
import in.strikes.ExpenseTrackerAPI.entity.Category;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.DuplicateResourceException;
import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.mapper.BudgetMapper;
import in.strikes.ExpenseTrackerAPI.repository.BudgetRepository;
import in.strikes.ExpenseTrackerAPI.repository.CategoryRepository;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final BudgetMapper budgetMapper;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public BudgetService(BudgetRepository budgetRepository,
                         BudgetMapper budgetMapper,
                         UserRepository userRepository,
                         CategoryRepository categoryRepository) {
        this.budgetRepository = budgetRepository;
        this.budgetMapper = budgetMapper;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    public BudgetResponseDTO createBudget(BudgetRequestDTO requestDTO) {
        Budget budget = budgetMapper.toEntity(requestDTO);

        if (budgetRepository.existsByUserIdAndCategoryId
                (requestDTO.getUserId(), requestDTO.getCategoryId())){
            throw new DuplicateResourceException("Budget already exists for this user and category");
        }

        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("USER NOT FOUND"));

        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("CATEGORY NOT FOUND"));

        budget.setUser(user);
        budget.setCategory(category);

        Budget saved = budgetRepository.save(budget);

        return budgetMapper.toDTO(saved);
    }

    public BudgetResponseDTO getBudget(Long id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BUDGET NOT FOUND"));

        return budgetMapper.toDTO(budget);
    }

    public List<BudgetResponseDTO> getAllBudget() {
        List<Budget> budgetList = budgetRepository.findAll();

        return budgetList.stream().map(budgetMapper::toDTO).toList();
    }

    public void deleteBudget(Long id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BUDGET NOT FOUND"));

        budgetRepository.delete(budget);
    }

    public BudgetResponseDTO updateBudget(Long id, UpdateBudgetRequestDTO requestDTO) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BUDGET NOT FOUND"));

        budget.setMonthlyLimit(requestDTO.getMonthlyLimit());

        Budget saved = budgetRepository.save(budget);

        return budgetMapper.toDTO(saved);
    }

    public List<BudgetResponseDTO> getAllBudgetOfOneUser(Long userId){
        List<Budget> budgetList = budgetRepository.findByUserId(userId);

        return budgetList.stream().map(budgetMapper :: toDTO).toList();
    }
}
