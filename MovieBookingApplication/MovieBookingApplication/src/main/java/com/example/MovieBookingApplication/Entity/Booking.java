package com.example.MovieBookingApplication.Entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="booking")
public class Booking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private Integer numberOfSeats;
	private LocalDateTime bookingTime;
	private Double price;
	@Enumerated(EnumType.STRING)
	private BookingStatus bookingStatus;
	
	@ElementCollection(fetch=FetchType.EAGER)
	@CollectionTable(name="booking_seat_numbers")
	private List<String> seatNumbers;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="user_id",nullable=false)
	private User user;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="show_id",nullable=false)
	private Show show;

	public void setBookingStatus(BookingStatus cancelled) {
		// TODO Auto-generated method stub
		
	}

	public BookingStatus getBookingStatus() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setUser(User user2) {
		// TODO Auto-generated method stub
		
	}

	public void setShow(Show show2) {
		// TODO Auto-generated method stub
		
	}

	public void setNumberOfSeats(Integer numberOfSeats) {
		// TODO Auto-generated method stub
		
	}

	public void setBookingTime(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}

	public void setBookingstatus(BookingStatus pending) {
		// TODO Auto-generated method stub
		
	}


	public void setPrice(Double calculateTotalAmount) {
		// TODO Auto-generated method stub
		
	}

	

}
