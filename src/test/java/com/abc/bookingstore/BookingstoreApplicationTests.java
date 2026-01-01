package com.abc.bookingstore;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.abc.bookingstore.controller.BookingManagementController;
import com.abc.bookingstore.entity.BookManagement;
import com.abc.bookingstore.repository.BookingManagementRepository;
import com.abc.bookingstore.service.BookManagementService;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.mockito.InjectMocks;
import org.mockito.Mock;

@SpringBootTest
class BookingstoreApplicationTests {

	@Mock
    private BookManagementService bookManagementService;

    @InjectMocks
    private BookingManagementController bookingManagementController;

    @Test
    public void testAddBook_ValidBook_ReturnsCreated() {
        BookManagement book = new BookManagement();
        book.setBookId(1);
        book.setBookTitle("Book Title");
        book.setAuthor("Author");
        book.setPrice(10.0);

        when(bookManagementService.addBook(any(BookManagement.class))).thenReturn(book);

        ResponseEntity<BookManagement> responseEntity = bookingManagementController.addBook(book);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(book, responseEntity.getBody());
    }

    @Test
    public void testFetchAllBooks_ReturnsListOfBooks() {
        List<BookManagement> books = Arrays.asList(
                new BookManagement(),
                new BookManagement()
        );

        when(bookManagementService.getAllBooks()).thenReturn(books);

        List<BookManagement> result = bookingManagementController.fetchAllBooks();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    public void testFetchBookDetails_ExistingBook_ReturnsBookDetails() {
        BookManagement book = new BookManagement();

        when(bookManagementService.getBookById(1)).thenReturn(book);

        ResponseEntity<BookManagement> responseEntity = bookingManagementController.fetchBookDetails(1);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(book, responseEntity.getBody());
    }

    @Test
    public void testFetchBookDetails_NonExistingBook_ReturnsNotFound() {
        when(bookManagementService.getBookById(999)).thenReturn(null);

        ResponseEntity<BookManagement> responseEntity = bookingManagementController.fetchBookDetails(999);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNull(responseEntity.getBody());
    }

    @Test
    public void testUpdateBook_ExistingBook_ReturnsUpdatedBook() {
        BookManagement existingBook = new BookManagement();
        BookManagement updatedBook = new BookManagement();

        when(bookManagementService.updateBook(any(BookManagement.class))).thenReturn(updatedBook);
        when(bookManagementService.getBookById(1)).thenReturn(existingBook);

        ResponseEntity<BookManagement> responseEntity = bookingManagementController.updateBook(updatedBook);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(updatedBook, responseEntity.getBody());
    }

    @Test
    public void testDeleteBook_ExistingBook_ReturnsNoContent() {
        int bookId = 1;

        doNothing().when(bookManagementService).deleteBook(bookId);

        ResponseEntity<Void> responseEntity = bookingManagementController.deleteBook(bookId);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNull(responseEntity.getBody());
    }
}