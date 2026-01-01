package com.abc.bookingstore.service;

import java.util.List;
import com.abc.bookingstore.entity.BookManagement;

	public interface BookManagementService {
		BookManagement addBook(BookManagement book);
		BookManagement updateBook(BookManagement book);
	    void deleteBook(int bookId);
	    List<BookManagement> getAllBooks();
	    BookManagement getBookById(int bookId);
	}

