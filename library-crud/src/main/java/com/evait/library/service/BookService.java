package com.evait.library.service;

import com.evait.library.dao.BookDAO;
import com.evait.library.exception.ValidationException;
import com.evait.library.model.Book;

import java.util.List;

public class BookService {

    private final BookDAO bookDAO;
    private final AuthorService authorService;

    public BookService(BookDAO bookDAO, AuthorService authorService) {
        this.bookDAO       = bookDAO;
        this.authorService = authorService;
    }

    public Book add(Book book) {
        validate(book);
        authorService.getById(book.getAuthorId());
        bookDAO.save(book);
        return book;
    }

    public List<Book> listAll() {
        return bookDAO.findAllActive();
    }

    public Book getById(int id) {
        return bookDAO.findById(id)
                .orElseThrow(() -> new ValidationException("No book found with id " + id));
    }

    public List<Book> search(String query) {
        if (query == null || query.isBlank())
            throw new ValidationException("Search query cannot be empty");
        return bookDAO.search(query.trim());
    }

    public Book update(int id, String title, String isbn, int authorId) {
        Book existing = getById(id);
        existing.setTitle(title.trim());
        existing.setIsbn(isbn.trim());
        existing.setAuthorId(authorId);
        validate(existing);
        authorService.getById(authorId);
        bookDAO.update(existing);
        return existing;
    }

    public void softDelete(int id) {
        getById(id);
        bookDAO.softDeleteById(id);
    }

    public void hardDelete(int id) {
        getById(id);
        bookDAO.deleteById(id);
    }

    private void validate(Book book) {
        if (book.getTitle() == null || book.getTitle().isBlank())
            throw new ValidationException("Title is required");
        if (book.getIsbn() == null || book.getIsbn().length() < 10)
            throw new ValidationException("ISBN must be at least 10 characters");
        if (book.getAuthorId() <= 0)
            throw new ValidationException("A valid author ID must be provided");
    }
}
