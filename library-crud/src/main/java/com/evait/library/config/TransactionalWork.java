package com.evait.library.config;

import java.sql.Connection;
import java.sql.SQLException;

@FunctionalInterface
public interface TransactionalWork {
    void execute(Connection conn) throws SQLException;
}
