package com.example.Booking.Service.DTO;

import java.time.LocalDateTime;

public class BookingResponseDTO {

	   private Long bookingId;
	    private String username;
	    private String eventName;
	    private int seatCount;
	    private LocalDateTime bookingDate;
	    
	    
	    
		public Long getBookingId() {
			return bookingId;
		}
		public void setBookingId(Long bookingId) {
			this.bookingId = bookingId;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEventName() {
			return eventName;
		}
		public void setEventName(String eventName) {
			this.eventName = eventName;
		}
		public int getSeatCount() {
			return seatCount;
		}
		public void setSeatCount(int seatCount) {
			this.seatCount = seatCount;
		}
		public LocalDateTime getBookingDate() {
			return bookingDate;
		}
		public void setBookingDate(LocalDateTime bookingDate) {
			this.bookingDate = bookingDate;
		}
}
