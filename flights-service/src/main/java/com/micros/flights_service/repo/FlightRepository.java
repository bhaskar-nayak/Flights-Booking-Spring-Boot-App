package com.micros.flights_service.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.micros.flights_service.model.Flight;

public interface FlightRepository extends CrudRepository<Flight, Long>{
	
	List<Flight> findBySourceAndDestinationAndDepartureTimeBetweenAndCabinClass(
			    String source,
		        String destination,
		        LocalDateTime departureStart,
		        LocalDateTime departureEnd,
		        String cabinClass
			);
	
}
