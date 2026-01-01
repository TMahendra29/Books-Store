package com.abc.bookingstore.controller;

	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.abc.bookingstore.entity.BookManagement;
import com.abc.bookingstore.service.BookManagementService;

import jakarta.validation.Valid;

	@RestController
	public class BookingManagementController {
		
		@Autowired
		private BookManagementService bookManagementService;
		
		@PostMapping("/save")
		public ResponseEntity<BookManagement> addBook(@Valid @RequestBody BookManagement book) {
			bookManagementService.addBook(book);
			ResponseEntity<BookManagement> responseEntity= new ResponseEntity<>(book,HttpStatus.CREATED);
			return responseEntity;
		}
		
		@GetMapping("/all")
		public List<BookManagement>fetchAllBooks(){
			List<BookManagement> books= bookManagementService.getAllBooks();
			return books;
		}
		@GetMapping("/{id}")
		public ResponseEntity <BookManagement> fetchBookDetails(@PathVariable("id")int bookId) {
			BookManagement book = bookManagementService.getBookById(bookId);
		
				return new ResponseEntity<>(book,HttpStatus.OK);
		}
		@PutMapping("/update")
		public ResponseEntity<BookManagement> updateBook(@RequestBody BookManagement book) {
			bookManagementService.updateBook(book);
			ResponseEntity<BookManagement>responseEntity= new ResponseEntity<>(book,HttpStatus.OK);
			return responseEntity;
		}
		@DeleteMapping("/{id}")
		public ResponseEntity<Void> deleteBook(@PathVariable("id")int bookId) {
			bookManagementService.deleteBook(bookId);
			ResponseEntity<Void> responseEntity= new ResponseEntity<>(HttpStatus.OK);
			return responseEntity;
		}
			

	}


