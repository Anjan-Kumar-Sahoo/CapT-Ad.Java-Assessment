package com.capT.book_service.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.capT.book_service.Entity.Book;
import com.capT.book_service.Repository.BookRepository;

@Service
public class BookService {
	private final BookRepository repo;

	public BookService(BookRepository repo) {
		super();
		this.repo = repo;
	}
	public Book createBook(Book b)
	{
		return repo.save(b);
	}
	public List<Book> getAllBooks()
	{
		return repo.findAll();
	}
	public Book getBookById(long id)
	{
		return repo.findById(id).orElse(null);
	}
	public Book updateBook(long id, Book b)
	{
		Book cb = getBookById(id);
		cb.setAuthor(b.getAuthor());
		cb.setTitle(b.getTitle());
		cb.setPrice(b.getPrice());
		cb.setQuantity(b.getQuantity());
		cb.setCategory(b.getCategory());
		cb.setIsbn(b.getIsbn());
		return repo.save(cb);
	}
	public String deleteBook(long id)
	{
		repo.deleteById(id);
		return "Book with ID "+id+" is been Deleted from DB";
	}
	
}
