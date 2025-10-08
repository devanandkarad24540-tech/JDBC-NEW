package com.sunbeam;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserDaoImpl extends Dao implements UserDao {

    public UserDaoImpl() throws Exception {

    }

    Scanner sc = new Scanner(System.in);
    @Override
    public User findByEmail(String email) throws Exception {
        User obj = null;
        String sql = "SELECT * FROM user where email = ?";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, email);
            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    int uid = rs.getInt("uid");
                    String name1 = rs.getString("name");
                    String  email1 = rs.getString("email");
                    String password = rs.getString("password");
                    String mobile =  rs.getString("mobile");
                    User u = new User(uid, name1, email1, password, mobile);
//                    System.out.println(fi);
                    obj = u;
                }
                return obj;
            }
        }
    }

    @Override
    public List<User> findAll() throws Exception {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM user";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    int uid = rs.getInt("uid");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String password = rs.getString("password");
                    String mobile =  rs.getString("mobile");
                    User u = new User(uid, name, email, password, mobile);
                    System.out.println(u);
//                    list.add(fi);
                }
                return list;
            }
        }    }

    @Override
    public int save(User u) throws Exception {
        String sql = "INSERT INTO user VALUES(?, ?, ?, ?, ?)";
        System.out.print("Enter user id: ");
        int uid = sc.nextInt();
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter email: ");
        String email = sc.next();
        System.out.print("Enter password: ");
        String password = sc.next();
        System.out.print("Enter mobile no.: ");
        String mobile = sc.next();
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, uid);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.setString(4, password);
            stmt.setString(5, mobile);

            int count = stmt.executeUpdate();
            return count;
        }
    }

    @Override
    public int update(User u) throws Exception {
        User user=new User();
        System.out.println("Enter uid");
        int userid=sc.nextInt();
        System.out.println("Enter Name:");
        String newName=sc.next();
        String sql="UPDATE USER SET NAME = ? WHERE uid = ? ";
        try(PreparedStatement stmt=con.prepareStatement(sql)){
            stmt.setString(1,newName);
            stmt.setInt(2,userid);
            int count=stmt.executeUpdate();
            return count;
        }
    }

    @Override
    public int deleteByEmail(String email) throws Exception {
        String sql = "DELETE FROM user WHERE email = ? ";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, email);
            int count = stmt.executeUpdate();
            return count;
        }    }

    @Override
    public User findById(int id) throws Exception {
        String sql = "SELECT * FROM user where uid = ?";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try(ResultSet rs = stmt.executeQuery()) {
                if(rs.next()) {
                    int uid = rs.getInt("uid");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String password = rs.getString("password");
                    String mobile =  rs.getString("mobile");
                    User u = new User(uid, name, email, password, mobile);
//                    System.out.println(u);
                    return u;
                }
            }
        }
        return null;
    }

    @Override
    public void close() throws Exception {
        super.close();
    }
}



