package in.strikes.ExpenseTrackerAPI.repository;

import in.strikes.ExpenseTrackerAPI.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}
