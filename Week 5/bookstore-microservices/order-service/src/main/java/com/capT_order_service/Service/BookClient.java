package com.capT_order_service.Service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.capT_order_service.Entity.Book;


@FeignClient(name="BOOK-SERVICE")
public interface BookClient {
	
	@PostMapping
	public Book saveBook(@RequestBody Book b);
	@GetMapping
	public List<Book> getBooks();
	@GetMapping("/{id}")
	public Book getBookById(@PathVariable long id);
	@DeleteMapping("/{id}")
	public String deleteBookById(@PathVariable long id);
	@PutMapping("/{id}")
	public Book updateBook(@PathVariable long id, @RequestBody Book b);

}
