package com.biblioteka.biblioteka.controller;

import com.biblioteka.biblioteka.model.Book;
import com.biblioteka.biblioteka.model.Loan;
import com.biblioteka.biblioteka.model.LoanStatus;
import com.biblioteka.biblioteka.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class MockPageController {

    private final List<Book> books = List.of(
            book(1L, "Pan Tadeusz", "Adam Mickiewicz", "Klasyka", 3, 3),
            book(2L, "Solaris", "Stanislaw Lem", "Fantastyka", 2, 0),
            book(3L, "Czysty kod", "Robert C. Martin", "Informatyka", 2, 1));

    private final User user = user(1L, "Anna", "Nowak");

    private final List<Loan> loans = List.of(
            loan(1L, user, books.get(0), LoanStatus.RESERVED, null),
            loan(2L, user, books.get(2), LoanStatus.BORROWED, LocalDate.now().plusDays(30)),
            loan(3L, user, books.get(1), LoanStatus.RETURNED, LocalDate.now().minusDays(5)));

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String catalog(@RequestParam(required = false) String q, Model model) {
        // atrapa: w wersji docelowej wywolanie bookService.search(q)
        List<Book> result = (q == null || q.isBlank()) ? books
                : books.stream()
                        .filter(b -> b.getTitle().toLowerCase().contains(q.toLowerCase())
                                || b.getAuthor().toLowerCase().contains(q.toLowerCase()))
                        .toList();
        model.addAttribute("books", result);
        model.addAttribute("q", q);
        return "books";
    }

    @GetMapping("/my-loans")
    public String myLoans(Model model) {
        model.addAttribute("loans", loans);
        return "my-loans";
    }

    @GetMapping("/librarian")
    public String librarian(Model model) {
        model.addAttribute("loans", loans);
        return "librarian";
    }

    // --- atrapy akcji: na razie tylko przekierowania, bez logiki ---

    @PostMapping("/books/{id}/reserve")
    public String reserve(@PathVariable Long id) {
        return "redirect:/my-loans";
    }

    @PostMapping("/my-loans/{id}/cancel")
    public String cancel(@PathVariable Long id) {
        return "redirect:/my-loans";
    }

    @PostMapping("/librarian/loans/{id}/borrow")
    public String borrow(@PathVariable Long id) {
        return "redirect:/librarian";
    }

    @PostMapping("/librarian/loans/{id}/return")
    public String giveBack(@PathVariable Long id) {
        return "redirect:/librarian";
    }

    @PostMapping("/librarian/books")
    public String addBook() {
        return "redirect:/librarian";
    }

    // --- pomocnicze metody tworzace atrapy ---

    private static Book book(Long id, String title, String author, String category, int total, int available) {
        Book b = new Book();
        b.setId(id);
        b.setTitle(title);
        b.setAuthor(author);
        b.setCategory(category);
        b.setTotalCopies(total);
        b.setAvailableCopies(available);
        return b;
    }

    private static User user(Long id, String firstName, String lastName) {
        User u = new User();
        u.setId(id);
        u.setFirstName(firstName);
        u.setLastName(lastName);
        return u;
    }

    private static Loan loan(Long id, User user, Book book, LoanStatus status, LocalDate dueDate) {
        Loan l = new Loan();
        l.setId(id);
        l.setUser(user);
        l.setBook(book);
        l.setStatus(status);
        l.setReservedAt(LocalDateTime.now().minusDays(2));
        l.setDueDate(dueDate);
        return l;
    }
}
