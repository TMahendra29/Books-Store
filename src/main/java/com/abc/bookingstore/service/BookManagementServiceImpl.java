package com.abc.bookingstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.bookingstore.entity.BookManagement;
import com.abc.bookingstore.exception.ResourceNotFoundException;
import com.abc.bookingstore.repository.BookingManagementRepository;

@Service
public class BookManagementServiceImpl implements BookManagementService  {
	
	@Autowired
	private BookingManagementRepository bookManagementRepo;

	@Override
	public BookManagement addBook(BookManagement book) {
		bookManagementRepo.save(book);
		return book;
	}

	@Override
	public BookManagement updateBook(BookManagement book) {
		Optional<BookManagement>optionalBook=bookManagementRepo.findById(book.getBookId());
		if(optionalBook.isEmpty()) {
			throw new ResourceNotFoundException("Book is not existing with id:"+book.getBookId());
		}
		bookManagementRepo.save(book);
		return book;
	}

	@Override
	public void deleteBook(int bookId) {
		Optional<BookManagement>optionalProduct=bookManagementRepo.findById(bookId);
		if(optionalProduct.isEmpty()) {
			throw new ResourceNotFoundException("Product is not existing with id:"+bookId);
		}
		BookManagement book=optionalProduct.get();
		bookManagementRepo.delete(book);
		
	}

	@Override
	public List<BookManagement> getAllBooks() {
		List<BookManagement> books=bookManagementRepo.findAll();
		return books;
	}

	@Override
	public BookManagement getBookById(int bookId) {
		Optional<BookManagement> optionalBook=bookManagementRepo.findById(bookId);
		if(optionalBook.isEmpty()){
		throw new ResourceNotFoundException("Product is not existing with id:"+bookId);
		}
		BookManagement book=optionalBook.get();
		return book;
	}

}
