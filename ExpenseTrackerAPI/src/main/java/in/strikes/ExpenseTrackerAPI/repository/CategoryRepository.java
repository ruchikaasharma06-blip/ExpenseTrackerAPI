package in.strikes.ExpenseTrackerAPI.repository;

import in.strikes.ExpenseTrackerAPI.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCaseAndUserId(String name, Long userId);

    boolean existsByNameAndUserIdAndIdNot(String name,Long userid,Long id);
}
