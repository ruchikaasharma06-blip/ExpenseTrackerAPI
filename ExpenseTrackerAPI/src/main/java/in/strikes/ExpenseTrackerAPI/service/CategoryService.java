package in.strikes.ExpenseTrackerAPI.service;

import in.strikes.ExpenseTrackerAPI.dto.category.CategoryRequestDTO;
import in.strikes.ExpenseTrackerAPI.dto.category.CategoryResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.category.UpdateCategoryRequestDTO;
import in.strikes.ExpenseTrackerAPI.entity.Category;
import in.strikes.ExpenseTrackerAPI.entity.User;
import in.strikes.ExpenseTrackerAPI.exception.DuplicateResourceException;
import in.strikes.ExpenseTrackerAPI.exception.ResourceNotFoundException;
import in.strikes.ExpenseTrackerAPI.repository.CategoryRepository;
import in.strikes.ExpenseTrackerAPI.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryService(CategoryRepository categoryRepository,UserRepository userRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public CategoryResponseDTO createCategory(CategoryRequestDTO requestDTO){
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!userRepository.existsById(requestDTO.getUserId())){
            throw new ResourceNotFoundException("User id does not exist");
        }

        if (categoryRepository.existsByNameIgnoreCaseAndUserId
                (requestDTO.getName(),requestDTO.getUserId())){
            throw new DuplicateResourceException
                    ("category already exists with User id "
                    + requestDTO.getUserId());
        }

        Category category = new Category();
        category.setName(requestDTO.getName());
        category.setUser(user);

        Category savedCategory = categoryRepository.save(category);

        return mapToDto(savedCategory);
    }

    public CategoryResponseDTO getCategory(Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Category with id " +id+ " does not exists"));

        return mapToDto(category);
    }

    public List<CategoryResponseDTO> getAllCategory(){
        List<Category> dtoList = categoryRepository.findAll();

        return dtoList.stream().map(this::mapToDto).toList();
    }

    public void deleteCategory(Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Category with id " +id+ " does not exists"));

        categoryRepository.delete(category);
    }

    public CategoryResponseDTO updateCategory(Long id, UpdateCategoryRequestDTO requestDTO){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Category with id " + id + " does not exists"));

        if (categoryRepository.existsByNameAndUserIdAndIdNot(requestDTO.getName(),category.getUser().getId(),id)){
            throw new DuplicateResourceException("Category already exists for this user");
        }

        category.setName(requestDTO.getName());

        categoryRepository.save(category);
        return mapToDto(category);
    }

    public CategoryResponseDTO mapToDto(Category category){
        CategoryResponseDTO responseDTO = new CategoryResponseDTO();

        responseDTO.setId(category.getId());
        responseDTO.setName(category.getName());
        responseDTO.setUserId(category.getUser().getId());
        responseDTO.setUserName(category.getUser().getName());

        return responseDTO;
    }
}
