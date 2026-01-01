package com.abc.bookingstore.repository;



	import org.springframework.data.jpa.repository.JpaRepository;

import com.abc.bookingstore.entity.BookManagement;

	public interface BookingManagementRepository extends JpaRepository <BookManagement,Integer> {

	}

