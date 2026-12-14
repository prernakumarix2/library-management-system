package com.newton.library.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="books")
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false) private String title;
 @NotBlank @Column(nullable=false) private String author;
 @Column(unique=true) private String isbn;
 private String category;
 @Min(0) private int totalCopies;
 @Min(0) private int availableCopies;
 public Book() {}
 public Book(String title,String author,String isbn,String category,int totalCopies) {
  this.title=title; this.author=author; this.isbn=isbn; this.category=category;
  this.totalCopies=totalCopies; this.availableCopies=totalCopies;
 }
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getAuthor(){return author;} public void setAuthor(String v){author=v;}
 public String getIsbn(){return isbn;} public void setIsbn(String v){isbn=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public int getTotalCopies(){return totalCopies;} public void setTotalCopies(int v){totalCopies=v;}
 public int getAvailableCopies(){return availableCopies;} public void setAvailableCopies(int v){availableCopies=v;}
}
