package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Orders;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.OrderRepository;

@Service // 🔥 VERY IMPORTANT
public class OrderServicesImpl implements OrderServices {

	@Autowired
	private OrderRepository orderRepository;

	@Override
	public Orders saveOrder(Orders order) {
		return orderRepository.save(order);
	}

	@Override
	public Orders findByRazorpayOrderId(String razorpayOrderId) {
		return orderRepository.findByRazorpayOrderId(razorpayOrderId);
	}

	@Override
	public void updateOrder(int id, Orders order) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteOrder(int id) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Orders> getOrders() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orders> getOrdersForUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}
}