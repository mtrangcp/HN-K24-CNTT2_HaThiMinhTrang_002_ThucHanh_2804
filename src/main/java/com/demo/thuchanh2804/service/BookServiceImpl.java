package com.demo.thuchanh2804.service;

import com.demo.thuchanh2804.model.entity.Book;
import com.demo.thuchanh2804.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepository repository;

    @Override
    public Page<Book> getAll(String keyword, int page, String sortField, String sortDir) {

        Sort sort = sortDir.equals("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();

        Pageable pageable = PageRequest.of(page, 5, sort);

        if (keyword != null && !keyword.trim().isEmpty()) {
            return repository
                    .findByTitleOrAuthor(
                            keyword, keyword, pageable
                    );
        }

        return repository.findAll(pageable);
    }

    @Override
    public void save(Book book) {
        repository.save(book);
    }

    @Override
    public Book findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public boolean isbnExists(String isbn) {
        return repository.existsByIsbn(isbn);
    }

    @Override
    public boolean isbnExistsForUpdate(String isbn, Long id) {
        return repository.existsByIsbnAndIdNot(isbn, id);
    }
}
