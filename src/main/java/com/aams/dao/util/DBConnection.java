package com.aams.dao.util;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public final class DBConnection {

    private static final String JNDI_NAME = "jdbc/animalDB";
    private static DataSource dataSource;

    private DBConnection() { }

    private static synchronized DataSource getDataSource() throws SQLException {
        if (dataSource == null) {
            try {
                Context ctx = new InitialContext();
                dataSource = (DataSource) ctx.lookup(JNDI_NAME);
            } catch (NamingException e) {
                throw new SQLException("JNDI lookup failed for " + JNDI_NAME, e);
            }
        }
        return dataSource;
    }

    public static Connection getConnection() throws SQLException {
        return getDataSource().getConnection();
    }
}