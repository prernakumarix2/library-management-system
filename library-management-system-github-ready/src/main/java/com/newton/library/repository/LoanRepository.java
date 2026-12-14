package com.newton.library.repository;
import com.newton.library.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface LoanRepository extends JpaRepository<Loan,Long> {
 List<Loan> findByReturnDateIsNull();
 List<Loan> findByMemberId(Long memberId);
 boolean existsByBookIdAndReturnDateIsNull(Long bookId);
}
