package com.evait.library.dao;

import com.evait.library.model.Book;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BookDAO {
    void save(Book book);
    Optional<Book> findById(int id);
    List<Book> findAll();
    List<Book> findAllActive();
    List<Book> findByAuthorId(int authorId);
    List<Book> search(String query);
    void update(Book book);
    void softDeleteById(int id);
    void deleteById(int id);
    void setAvailability(int bookId, boolean available, Connection conn) throws SQLException;
}
