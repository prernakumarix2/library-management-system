package com.newton.library.controller;
import com.newton.library.model.*;
import com.newton.library.service.LibraryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api")
public class LibraryController {
 private final LibraryService service;
 public LibraryController(LibraryService s){service=s;}
 @GetMapping("/books") public List<Book> books(@RequestParam(required=false) String q){return q==null?service.allBooks():service.searchBooks(q);}
 @PostMapping("/books") @ResponseStatus(HttpStatus.CREATED) public Book addBook(@Valid @RequestBody Book b){return service.addBook(b);}
 @PutMapping("/books/{id}") public Book updateBook(@PathVariable Long id,@Valid @RequestBody Book b){return service.updateBook(id,b);}
 @DeleteMapping("/books/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteBook(@PathVariable Long id){service.deleteBook(id);}
 @GetMapping("/members") public List<Member> members(){return service.allMembers();}
 @PostMapping("/members") @ResponseStatus(HttpStatus.CREATED) public Member addMember(@Valid @RequestBody Member m){return service.addMember(m);}
 @DeleteMapping("/members/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteMember(@PathVariable Long id){service.deleteMember(id);}
 @PostMapping("/loans/issue") @ResponseStatus(HttpStatus.CREATED) public Loan issue(@RequestParam Long bookId,@RequestParam Long memberId){return service.issue(bookId,memberId);}
 @PostMapping("/loans/{id}/return") public Map<String,Object> returnBook(@PathVariable Long id){return Map.of("message","Book returned","fine",service.returnBook(id));}
 @GetMapping("/loans") public List<Loan> loans(){return service.allLoans();}
 @GetMapping("/loans/active") public List<Loan> active(){return service.activeLoans();}
 @GetMapping("/loans/{id}/fine") public Map<String,Object> fine(@PathVariable Long id){return Map.of("loanId",id,"fine",service.fine(id));}
}
