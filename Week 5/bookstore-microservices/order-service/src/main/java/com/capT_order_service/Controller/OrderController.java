package com.capT_order_service.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capT_order_service.Entity.Order;
import com.capT_order_service.Service.OrderService;

@RestController @RequestMapping("/api/orders")
public class OrderController {

	private final OrderService service;

	public OrderController(OrderService service) {
		super();
		this.service = service;
	}

	@PostMapping
	public Order saveOrder(@RequestBody Order o)
	{
		return service.createOrder(o);
	}
	@GetMapping
	public List<Order> getOrders()
	{
		return service.getAllOrders();
	}
	@GetMapping("/{id}")
	public Order getOrderById(@PathVariable long id)
	{
		return service.getOrderById(id);
	}
	@DeleteMapping("/{id}")
	public String deleteOrderById(@PathVariable long id)
	{
		return service.deleteOrder(id);
	}
	@PutMapping("/{id}")
	public Order updateOrder(@PathVariable long id, @RequestBody Order o)
	{
		return service.updateOrder(id, o);
	}
}
