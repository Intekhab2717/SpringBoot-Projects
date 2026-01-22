package com.jpa.test;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.test.bookService.BookServices;
import com.jpa.test.entity.Book;

@RestController
public class DevToolsTest {

	//@RequestMapping(value="/test", method=RequestMethod.GET)
	@Autowired(required=true)
	public BookServices bookService;
	
	//Normal code without status/Respose code
	@GetMapping("/AllBooks")
	
//	public List<Book> getAllBooks(){
//		return this.bookService.getAllBooks();
//	}
	
	//Normal code with status/Respose code.
	public ResponseEntity<List<Book>> getAllBooks(){
		List<Book> list1=bookService.getAllBooks();
		if(list1.size()<=0) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); 
		}
		return ResponseEntity.of(Optional.of(list1));
	}
	//Normal code without status/Respose code
	@GetMapping("/Book/{id}")
//	public Book getBook(@PathVariable("id")int id){
//		return bookService.getBook(id);
//	}
	//Normal code with status/Respose code
	public ResponseEntity<Book> getBook(@PathVariable("id")int id){
		Book book=bookService.getBook(id);
		if(book==null) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.of(Optional.of(book));
	}
	@PostMapping("/Book")
	public ResponseEntity<Book> addBook(@RequestBody Book b) {
		Book b1=null;
		try {
		b1=this.bookService.addBook(b);
		System.out.println(b);
		return ResponseEntity.of(Optional.of(b1));
		
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	//withput status
	@DeleteMapping("/Book/{id}")
//	public void deleteBook(@PathVariable("id")int id){
//		this.bookService.deleteBook(id);
//	}
	//with staus
	public ResponseEntity<Void> deleteBook(@PathVariable("id")int id){
		try {
			this.bookService.deleteBook(id);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}catch(Exception e) {
			e.printStackTrace();
			return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	@PutMapping("/Book/{id}")
	public Book updateBook(@RequestBody Book b,@PathVariable("id")int id) {
		this.bookService.updateBook(b,id);
		return b;	
	}
	//sorting
//	@GetMapping("/SortBooks")
//	public Set<Book> sortBooks(){
//		return bookService.sortBooks();
//	}
}
