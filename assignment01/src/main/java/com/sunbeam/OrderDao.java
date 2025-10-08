package com.sunbeam;

import java.util.List;

public interface OrderDao extends AutoCloseable{
    // Methods for Order
    int saveOrder(Order order) throws Exception;
    Order findOrderById(int orderId) throws Exception;
    List<Order> findOrdersByUserId(int userId) throws Exception;
    List<Order> findAllOrders() throws Exception;
    int updateOrderStatus(int orderId, String status) throws Exception;

    // Methods for OrderDetails
    int saveOrderDetail(org.example.OrderDetail detail) throws Exception;
    List<org.example.OrderDetail> findOrderDetailsByOrderId(int orderId) throws Exception;
}
