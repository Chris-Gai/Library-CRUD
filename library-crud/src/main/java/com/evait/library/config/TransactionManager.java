package com.evait.library.config;

import com.evait.library.exception.DataAccessException;

import java.sql.Connection;
import java.sql.SQLException;

public class TransactionManager {

    public void execute(TransactionalWork work) {
        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            try {
                work.execute(conn);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw new DataAccessException("Transaction failed and was rolled back", e);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not open connection for transaction", e);
        }
    }
}
