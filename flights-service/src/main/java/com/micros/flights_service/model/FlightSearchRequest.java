package com.micros.flights_service.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class FlightSearchRequest {
	 private String source;
	    private String destination;
	    @JsonFormat(pattern = "yyyy-MM-dd")
	    private LocalDate departureDate;
	    @JsonFormat(pattern = "yyyy-MM-dd")
	    private LocalDate returnDate;
	    private String cabinClass;
	    private int adults;
	    private int children;
		public String getSource() {
			return source;
		}
		public void setSource(String source) {
			this.source = source;
		}
		public String getDestination() {
			return destination;
		}
		public void setDestination(String destination) {
			this.destination = destination;
		}
		public LocalDate getDepartureDate() {
			return departureDate;
		}
		public void setDepartureDate(LocalDate departureDate) {
			this.departureDate = departureDate;
		}
		public LocalDate getReturnDate() {
			return returnDate;
		}
		public void setReturnDate(LocalDate returnDate) {
			this.returnDate = returnDate;
		}
		public String getCabinClass() {
			return cabinClass;
		}
		public void setCabinClass(String cabinClass) {
			this.cabinClass = cabinClass;
		}
		public int getAdults() {
			return adults;
		}
		public void setAdults(int adults) {
			this.adults = adults;
		}
		public int getChildren() {
			return children;
		}
		public void setChildren(int children) {
			this.children = children;
		}
	    
}
