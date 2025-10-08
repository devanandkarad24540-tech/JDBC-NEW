package com.sunbeam;

import java.awt.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FoodItemDaoImpl extends Dao implements FoodItemDao {
    Scanner sc = new Scanner(System.in);

    public FoodItemDaoImpl() throws Exception {
        super();
    }

    @Override
    public FoodItem findByName(String name) throws Exception {
//        FoodItem fi = new FoodItem();
        FoodItem obj = null;
        String sql = "SELECT * FROM food where name = ?";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, name);
            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    int fid = rs.getInt("fid");
                    String name1 = rs.getString("name");
                    double price = rs.getDouble("price");
                    String description = rs.getString("description");
                    String image =  rs.getString("image");
                    FoodItem fi = new FoodItem(fid, name1, price, description, image);
//                    System.out.println(fi);
                    obj = fi;
                }
                return obj;
            }
        }
    }

    @Override
    public FoodItem findById(int id) throws Exception {
//        FoodItem fi = new FoodItem();
        String sql = "SELECT * FROM food where fid = ?";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try(ResultSet rs = stmt.executeQuery()) {
                if(rs.next()) {
                    int fid = rs.getInt("fid");
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    String description = rs.getString("description");
                    String image =  rs.getString("image");
                    FoodItem fi = new FoodItem(fid, name, price, description, image);
//                   System.out.println(fi);
                    return fi;
                }
            }
        }
        return null;
    }

    @Override
    public List<FoodItem> findAll() throws Exception {
        List<FoodItem> list = new ArrayList<>();
        String sql = "SELECT * FROM food";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    int fid = rs.getInt("fid");
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    String description = rs.getString("description");
                    String image =  rs.getString("image");
                    FoodItem fi = new FoodItem(fid, name, price, description, image);
                    System.out.println(fi);
//                    list.add(fi);
                }
                return list;
            }
        }
    }

    @Override
    public int save(FoodItem item) throws Exception {
        String sql = "INSERT INTO food VALUES(?, ?, ?, ?, ?)";
        System.out.print("Enter Food id: ");
        int fid = sc.nextInt();
        System.out.print("Enter Food name: ");
        String name = sc.next();
        System.out.print("Enter Food price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Food description (10-20 words): ");
        String description = sc.next();
        System.out.print("Enter Food image name (e.g. xyz.jpg): ");
        String image = sc.next();
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, fid);
            stmt.setString(2, name);
            stmt.setDouble(3, price);
            stmt.setString(4, description);
            stmt.setString(5, image);

            int count = stmt.executeUpdate();
            return count;
        }
    }

    @Override
    public int updatePrice(int id, double newPrice) throws Exception {
        String sql = "UPDATE food SET price = ? where fid = ? ";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setDouble(1, newPrice);
            stmt.setInt(2, id);
            int count = stmt.executeUpdate();
            return count;
        }
    }

    @Override
    public int deleteById(int id) throws Exception {
        String sql = "DELETE FROM food WHERE fid = ? ";
        try(PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int count = stmt.executeUpdate();
            return count;
        }
    }

    @Override
    public void close() throws Exception {

    }
}
