package com.unionplace.customer.management.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/** 고객 조회 이력을 남기고 찾는다. */
public class CustomerAuditDao {

    private static final String DB_URL = "jdbc:postgresql://10.0.0.5:5432/customer";
    private static final String DB_USER = "customer_admin";
    private static final String DB_PASSWORD = "example-only-not-real";

    public int countByCustomer(String customerName) throws Exception {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT COUNT(*) FROM customer_audit WHERE customer_name = '" + customerName + "'");
        rs.next();
        return rs.getInt(1);
    }

    public void deleteByCustomer(String customerName) throws Exception {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        conn.createStatement().executeUpdate(
            "DELETE FROM customer_audit WHERE customer_name = '" + customerName + "'");
    }
}
