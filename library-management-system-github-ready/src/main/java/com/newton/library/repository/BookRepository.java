package com.newton.library.repository;
import com.newton.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookRepository extends JpaRepository<Book,Long> {
 boolean existsByIsbn(String isbn);
 List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title,String author);
}
