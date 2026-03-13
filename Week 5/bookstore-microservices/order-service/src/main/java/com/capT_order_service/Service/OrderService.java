package com.capT_order_service.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.capT_order_service.Entity.Order;
import com.capT_order_service.Repository.OrderRepository;
import com.capT_order_service.client.BookClient;
import com.capT_order_service.dto.BookDTO;

@Service
public class OrderService {

	private final OrderRepository repo;
	private final BookClient bookClient;

	public OrderService(OrderRepository repo, BookClient bookClient) {
		super();
		this.repo = repo;
		this.bookClient = bookClient;
	}

	public Order createOrder(Order o)
	{
		BookDTO book = bookClient.getBookById(o.getBookId());
		o.setTotalPrice(book.getPrice() * o.getQuantity());
		o.setStatus("PLACED");
		return repo.save(o);
	}
	public List<Order> getAllOrders()
	{
		return repo.findAll();
	}
	public Order getOrderById(long id)
	{
		return repo.findById(id).orElse(null);
	}
	public Order updateOrder(long id, Order o)
	{
		Order co = getOrderById(id);
		co.setStatus(o.getStatus());
		return repo.save(co);
	}
	public String deleteOrder(long id)
	{
		repo.deleteById(id);
		return "Order with ID "+id+" is been Deleted from DB";
	}

}
