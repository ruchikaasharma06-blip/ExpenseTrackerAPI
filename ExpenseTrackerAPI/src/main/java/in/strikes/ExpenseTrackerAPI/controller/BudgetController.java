package in.strikes.ExpenseTrackerAPI.controller;

import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.BudgetResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.budget.UpdateBudgetRequestDTO;
import in.strikes.ExpenseTrackerAPI.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/budget")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<BudgetResponseDTO> createBudget(@Valid @RequestBody BudgetRequestDTO requestDTO){
        BudgetResponseDTO dto = budgetService.createBudget(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BudgetResponseDTO> getBudget(@PathVariable Long id){
        BudgetResponseDTO budget = budgetService.getBudget(id);

        return ResponseEntity.ok(budget);
    }

    @GetMapping
    public ResponseEntity<List<BudgetResponseDTO>> getAllBudget(){
        List<BudgetResponseDTO> dtoList = budgetService.getAllBudget();

        return ResponseEntity.ok(dtoList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BudgetResponseDTO> updateBudget
            (@PathVariable Long id, @Valid @RequestBody UpdateBudgetRequestDTO dto){
        BudgetResponseDTO responseDTO = budgetService.updateBudget(id,dto);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> deleteBudget(@PathVariable Long id){
        budgetService.deleteBudget(id);

        return ResponseEntity.ok(Map.of("message", "Budget deleted successfully"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BudgetResponseDTO>> getBudgetByUser(@PathVariable Long userId){
        List<BudgetResponseDTO> dtoList = budgetService.getAllBudgetOfOneUser(userId);

        return ResponseEntity.ok(dtoList);
    }
}
