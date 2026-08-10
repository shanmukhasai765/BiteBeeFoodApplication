package com.cg.BiteBeeFoodApplication.controller;

import java.util.Date;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.cg.BiteBeeFoodApplication.count.Logic;
import com.cg.BiteBeeFoodApplication.entity.Orders;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.service.OrderServices;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;

@Controller
public class OrderController {

	@Autowired
	private OrderServices orderServices;

	@Autowired
	private RazorpayClient razorpayClient;

	@Value("${razorpay.key.id}")
	private String razorpayKeyId;   // 👈 add this field

	@PostMapping("/product/order")
	public String placeOrder(@ModelAttribute Orders order, HttpSession session, Model model) throws Exception {
		User user = (User) session.getAttribute("loggedUser");
		double totalAmount = Logic.countTotal(order.getoPrice(), order.getoQuantity());
		order.setTotalAmount(totalAmount);
		order.setOrderDate(new Date());
		order.setUser(user);
		order.setPaymentStatus("PENDING");
		orderServices.saveOrder(order);

		// 🔥 Create Razorpay Order
		JSONObject options = new JSONObject();
		options.put("amount", (int) (totalAmount * 100)); // in paise
		options.put("currency", "INR");
		options.put("receipt", "order_" + order.getoId());
		Order razorpayOrder = razorpayClient.orders.create(options);

		order.setRazorpayOrderId(razorpayOrder.get("id"));
		orderServices.saveOrder(order);

		model.addAttribute("razorpayOrderId", razorpayOrder.get("id"));
		model.addAttribute("amount", totalAmount);
		model.addAttribute("razorpayKeyId", razorpayKeyId);   // 👈 add this line

		return "payment_page";
	}

	@GetMapping("/payment/success")
	public String paymentSuccess(@RequestParam String paymentId, @RequestParam String orderId,
			@RequestParam String signature) {
		Orders order = orderServices.findByRazorpayOrderId(orderId);
		order.setPaymentStatus("PAID");
		order.setPaymentId(paymentId);
		orderServices.saveOrder(order);
		return "Order_success";
	}
}