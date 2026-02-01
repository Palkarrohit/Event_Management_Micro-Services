package com.example.Booking.Service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.example.Booking.Service.Entity.BookingEntity;

import feign.Param;
import jakarta.persistence.LockModeType;

public interface BookingRepository extends JpaRepository<BookingEntity,Long> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT b FROM BookingEntity b WHERE b.eventName= :eventName")
	Optional<BookingEntity> lockByEventName(@Param("eventName") String eventName);
}
