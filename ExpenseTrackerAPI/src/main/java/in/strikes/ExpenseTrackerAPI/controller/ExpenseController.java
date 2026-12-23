package in.strikes.ExpenseTrackerAPI.controller;

import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.expense.ExpenseResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.expense.UpdateExpenseRequestDTO;
import in.strikes.ExpenseTrackerAPI.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(@Valid @RequestBody ExpenseRequestDTO requestDTO){
        ExpenseResponseDTO dto = expenseService.createExpense(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getExpense(@PathVariable Long id){
        ExpenseResponseDTO dto = expenseService.getExpense(id);

        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpense(){
        List<ExpenseResponseDTO> dtoList = expenseService.getAllExpense();

        return ResponseEntity.ok(dtoList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);

        return ResponseEntity.ok(Map.of("message", "Expense deleted successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense
            (@PathVariable Long id, @Valid @RequestBody UpdateExpenseRequestDTO expense){
        ExpenseResponseDTO dto = expenseService.updateExpense(id,expense);

        return ResponseEntity.ok(dto);
    }
}
