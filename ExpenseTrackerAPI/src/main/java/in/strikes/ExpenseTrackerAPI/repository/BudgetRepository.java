package in.strikes.ExpenseTrackerAPI.repository;

import in.strikes.ExpenseTrackerAPI.entity.Budget;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    @EntityGraph(attributePaths = {"user", "category"})
    List<Budget> findAll();

    @EntityGraph(attributePaths = {"user", "category"})
    List<Budget> findByUserId(Long userId);

    boolean existsByUserIdAndCategoryId(Long userId, Long categoryId);
}
