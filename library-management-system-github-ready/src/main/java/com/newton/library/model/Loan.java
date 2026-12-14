package com.newton.library.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="loans")
public class Loan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Book book;
 @ManyToOne(optional=false) private Member member;
 @Column(nullable=false) private LocalDate issueDate;
 @Column(nullable=false) private LocalDate dueDate;
 private LocalDate returnDate;
 public Loan() {}
 public Loan(Book b,Member m,LocalDate issue,LocalDate due){book=b;member=m;issueDate=issue;dueDate=due;}
 public Long getId(){return id;} public Book getBook(){return book;} public Member getMember(){return member;}
 public LocalDate getIssueDate(){return issueDate;} public LocalDate getDueDate(){return dueDate;}
 public LocalDate getReturnDate(){return returnDate;} public void setReturnDate(LocalDate v){returnDate=v;}
}
