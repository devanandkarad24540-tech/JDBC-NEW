package com.sunbeam;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dao implements AutoCloseable {

    protected Connection con;

    public Dao() throws Exception{
        DriverManager DbUtil;
        con = DbUtil.getConnection();
    }

    @Override
    public void close() throws Exception {

    }
}
