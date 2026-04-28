package com.demo.thuchanh2804.service;

import com.demo.thuchanh2804.model.entity.Book;
import org.springframework.data.domain.Page;

public interface BookService {
    Page<Book> getAll(String keyword, int page, String sortField, String sortDir);

    void save(Book book);

    Book findById(Long id);

    void delete(Long id);

    boolean isbnExists(String isbn);

    boolean isbnExistsForUpdate(String isbn, Long id);


}
