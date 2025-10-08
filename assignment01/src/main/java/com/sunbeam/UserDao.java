package com.sunbeam;

import java.util.List;

public interface UserDao extends AutoCloseable{
    org.example.User findByEmail(String email) throws Exception;
    List<org.example.User> findAll() throws Exception;
    int save(org.example.User u) throws Exception;
    int update(org.example.User u) throws Exception;
    int deleteByEmail(String email) throws Exception;
    org.example.User findById(int id) throws Exception; // Added for convenience
}
