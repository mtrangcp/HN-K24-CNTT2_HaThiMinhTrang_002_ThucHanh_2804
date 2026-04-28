package com.demo.thuchanh2804.controller;

import com.demo.thuchanh2804.service.BookService;
import com.demo.thuchanh2804.model.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Year;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping
    public String listBooks(
            Model model,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "title") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {

        var bookPage = service.getAll(keyword, page, sortField, sortDir);

        model.addAttribute("bookPage", bookPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir",
                sortDir.equals("asc") ? "desc" : "asc");

        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("isEdit", false);
        return "form";
    }

    @PostMapping("/save")
    public String saveBook(
            @Valid @ModelAttribute("book") Book book,
            BindingResult result,
            Model model
    ) {

        int currentYear = Year.now().getValue();

        if (book.getPublicationYear() != null &&
                book.getPublicationYear() > currentYear) {
            result.rejectValue("publicationYear",
                    null,
                    "Năm xuất bản không hợp lệ");
        }

        if (book.getId() == null) {
            if (service.isbnExists(book.getIsbn())) {
                result.rejectValue("isbn",
                        null,
                        "ISBN đã tồn tại");
            }
        } else {
            if (service.isbnExistsForUpdate(book.getIsbn(), book.getId())) {
                result.rejectValue("isbn",
                        null,
                        "ISBN đã tồn tại");
            }
        }

        if (result.hasErrors()) {
            model.addAttribute("isEdit", book.getId() != null);
            return "form";
        }

        service.save(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model
    ) {
        model.addAttribute("book", service.findById(id));
        model.addAttribute("isEdit", true);
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/books";
    }





}
