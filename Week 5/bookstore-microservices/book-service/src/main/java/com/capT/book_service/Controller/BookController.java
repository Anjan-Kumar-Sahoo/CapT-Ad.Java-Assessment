package com.capT.book_service.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capT.book_service.Entity.Book;
import com.capT.book_service.Service.BookService;

@RestController @RequestMapping("/api/books")
public class BookController {

	BookService service;

	public BookController(BookService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public Book saveBook(@RequestBody Book b)
	{
		return service.createBook(b);
	}
	@GetMapping
	public List<Book> getBooks()
	{
		return service.getAllBooks();
	}
	@GetMapping("/{id}")
	public Book getBookById(@PathVariable long id)
	{
		return service.getBookById(id);
	}
	@DeleteMapping("/{id}")
	public String deleteBookById(@PathVariable long id)
	{
		return service.deleteBook(id);
	}
	@PutMapping("/{id}")
	public Book updateBook(@PathVariable long id, @RequestBody Book b)
	{
		return service.updateBook(id, b);
	}
}
