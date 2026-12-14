package com.newton.library.service;
import com.newton.library.model.*;
import com.newton.library.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LibraryService {
 private final BookRepository books; private final MemberRepository members; private final LoanRepository loans;
 @Value("${library.loan-days:14}") private int loanDays;
 @Value("${library.fine-per-day:2}") private double finePerDay;
 public LibraryService(BookRepository b,MemberRepository m,LoanRepository l){books=b;members=m;loans=l;}
 public List<Book> allBooks(){return books.findAll();}
 public List<Book> searchBooks(String q){return books.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q,q);}
 public Book addBook(Book b){if(b.getTotalCopies()<1) throw new IllegalArgumentException("Total copies must be at least 1");
  b.setAvailableCopies(b.getTotalCopies()); return books.save(b);}
 public Book updateBook(Long id,Book input){Book b=books.findById(id).orElseThrow(()->new IllegalArgumentException("Book not found"));
  int issued=b.getTotalCopies()-b.getAvailableCopies();
  if(input.getTotalCopies()<issued) throw new IllegalArgumentException("Total copies cannot be less than issued copies");
  b.setTitle(input.getTitle());b.setAuthor(input.getAuthor());b.setIsbn(input.getIsbn());b.setCategory(input.getCategory());
  b.setTotalCopies(input.getTotalCopies());b.setAvailableCopies(input.getTotalCopies()-issued);return books.save(b);}
 public void deleteBook(Long id){Book b=books.findById(id).orElseThrow(()->new IllegalArgumentException("Book not found"));
  if(b.getAvailableCopies()!=b.getTotalCopies()) throw new IllegalArgumentException("Cannot delete a book with active loans"); books.delete(b);}
 public List<Member> allMembers(){return members.findAll();}
 public Member addMember(Member m){if(members.existsByEmail(m.getEmail())) throw new IllegalArgumentException("Email already registered");return members.save(m);}
 public void deleteMember(Long id){Member m=members.findById(id).orElseThrow(()->new IllegalArgumentException("Member not found"));
  if(loans.findByMemberId(id).stream().anyMatch(x->x.getReturnDate()==null)) throw new IllegalArgumentException("Member has active loans");members.delete(m);}
 @Transactional public Loan issue(Long bookId,Long memberId){
  Book b=books.findById(bookId).orElseThrow(()->new IllegalArgumentException("Book not found"));
  Member m=members.findById(memberId).orElseThrow(()->new IllegalArgumentException("Member not found"));
  if(b.getAvailableCopies()<1) throw new IllegalArgumentException("No copies available");
  b.setAvailableCopies(b.getAvailableCopies()-1);
  return loans.save(new Loan(b,m,LocalDate.now(),LocalDate.now().plusDays(loanDays)));
 }
 @Transactional public double returnBook(Long loanId){
  Loan loan=loans.findById(loanId).orElseThrow(()->new IllegalArgumentException("Loan not found"));
  if(loan.getReturnDate()!=null) throw new IllegalArgumentException("Book already returned");
  loan.setReturnDate(LocalDate.now()); Book b=loan.getBook();b.setAvailableCopies(b.getAvailableCopies()+1);
  long late=Math.max(0,ChronoUnit.DAYS.between(loan.getDueDate(),LocalDate.now()));
  return late*finePerDay;
 }
 public List<Loan> activeLoans(){return loans.findByReturnDateIsNull();}
 public List<Loan> allLoans(){return loans.findAll();}
 public double fine(Long loanId){Loan l=loans.findById(loanId).orElseThrow(()->new IllegalArgumentException("Loan not found"));
  LocalDate end=l.getReturnDate()==null?LocalDate.now():l.getReturnDate();
  return Math.max(0,ChronoUnit.DAYS.between(l.getDueDate(),end))*finePerDay;}
}
