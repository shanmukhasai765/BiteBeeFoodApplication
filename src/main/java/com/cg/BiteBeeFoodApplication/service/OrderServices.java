package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Orders;
import com.cg.BiteBeeFoodApplication.entity.User;

@Service
public interface OrderServices {

	Orders saveOrder(Orders order);

	void updateOrder(int id, Orders order);

	void deleteOrder(int id);

	List<Orders> getOrders();

	List<Orders> getOrdersForUser(User user);

	Orders findByRazorpayOrderId(String razorpayOrderId);
}