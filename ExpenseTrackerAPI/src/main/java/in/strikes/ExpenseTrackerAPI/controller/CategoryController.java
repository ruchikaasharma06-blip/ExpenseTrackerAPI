package in.strikes.ExpenseTrackerAPI.controller;

import in.strikes.ExpenseTrackerAPI.dto.category.CategoryRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.category.CategoryResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.category.UpdateCategoryRequestDTO;
import in.strikes.ExpenseTrackerAPI.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO requestDTO){
        CategoryResponseDTO categoryResponseDTO = categoryService.createCategory(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategory(@PathVariable Long id){
        CategoryResponseDTO dto = categoryService.getCategory(id);

        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategory(){
        List<CategoryResponseDTO> dtoList = categoryService.getAllCategory();

        return ResponseEntity.ok(dtoList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);

        return ResponseEntity.ok(Map.of("message", "Category deleted successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory
            (@PathVariable Long id, @Valid @RequestBody UpdateCategoryRequestDTO requestDTO){
        CategoryResponseDTO dto = categoryService.updateCategory(id,requestDTO);

        return ResponseEntity.ok(dto);
    }
}

