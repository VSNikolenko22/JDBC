package com.example.tanzel.controller;

import com.example.tanzel.model.Book;
import com.example.tanzel.repository.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
public class BookController {
    private final BookRepository repository;

    public BookController(BookRepository repository) {
        this.repository = repository;
    }

    @GetMapping({"/", "/login"})
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String list(@RequestParam(defaultValue = "") String q, Model model) {
        model.addAttribute("books", q.isBlank() ? repository.findAll() : repository.search(q));
        model.addAttribute("q", q);
        return "books/list";
    }

    @GetMapping("/books/new")
    public String newBook(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("pageTitle", "Добавяне на книга");
        model.addAttribute("formAction", "/books");
        return "books/form";
    }

    @GetMapping("/books/{id}/edit")
    public String edit(@PathVariable long id, Model model, RedirectAttributes redirect) {
        var book = repository.findById(id);
        if (book.isEmpty()) {
            redirect.addFlashAttribute("message", "Книгата не е намерена.");
            return "redirect:/books";
        }
        model.addAttribute("book", book.get());
        model.addAttribute("pageTitle", "Редактиране на книга");
        model.addAttribute("formAction", "/books/" + id);
        return "books/form";
    }

    @PostMapping("/books")
    public String create(@ModelAttribute Book book, RedirectAttributes redirect) {
        if (!isValid(book)) {
            redirect.addFlashAttribute("message", "Попълнете коректно всички полета.");
            return "redirect:/books/new";
        }
        repository.save(book);
        redirect.addFlashAttribute("message", "Книгата е добавена успешно.");
        return "redirect:/books";
    }

    @PostMapping("/books/{id}")
    public String update(@PathVariable long id, @ModelAttribute Book book, RedirectAttributes redirect) {
        book.setId(id);
        if (!isValid(book)) {
            redirect.addFlashAttribute("message", "Попълнете коректно всички полета.");
            return "redirect:/books/" + id + "/edit";
        }
        redirect.addFlashAttribute("message", repository.update(book)
                ? "Промените са записани." : "Книгата не е намерена.");
        return "redirect:/books";
    }

    @PostMapping("/books/{id}/delete")
    public String delete(@PathVariable long id, RedirectAttributes redirect) {
        redirect.addFlashAttribute("message", repository.deleteById(id)
                ? "Книгата е изтрита." : "Книгата не е намерена.");
        return "redirect:/books";
    }

    private boolean isValid(Book book) {
        return book.getTitle() != null && !book.getTitle().isBlank()
                && book.getAuthor() != null && !book.getAuthor().isBlank()
                && book.getPublicationYear() > 0 && book.getPublicationYear() <= 2100
                && book.getPrice() != null && book.getPrice().compareTo(BigDecimal.ZERO) >= 0;
    }
}
