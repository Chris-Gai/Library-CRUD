package com.evait.library.dao;

import com.evait.library.model.Loan;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface LoanDAO {
    void save(Loan loan, Connection conn) throws SQLException;
    Optional<Loan> findById(int id);
    List<Loan> findAll();
    List<Loan> findByBookId(int bookId);
    List<Loan> findOutstanding();
    void returnLoan(int loanId, Connection conn) throws SQLException;
    void deleteById(int id);
}
