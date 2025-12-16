package com.micros.flights_service.service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micros.flights_service.model.Flight;
import com.micros.flights_service.model.FlightSearchRequest;
import com.micros.flights_service.repo.FlightRepository;
import com.micros.flights_service.util.Response;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class FlightServiceimpl implements FlightService{

	@Autowired
	private FlightRepository flightRepository;
	@Override
	public Response addFlight(Flight flight) {
	Response response = new Response();
	try {
		flightRepository.save(flight);
		response.setMessage("Adding Flight is Successfully");
		response.setOperation(true);
		response.setStatusCode(200);
	}catch(Exception e) {
		response.setMessage(e.getMessage() + "Adding Flight is Failed");
		response.setOperation(false);
		response.setStatusCode(500);
	}
		return response;
	}
	@Override
	public List<Flight> list() {
		return (List<Flight>) flightRepository.findAll();
	}
	@Override
	public Flight getFlightById(Long id) {
		
		return flightRepository.findById(id).get();
	}
	@Override
	@CircuitBreaker(name ="flightSearchCircuitBreaker", fallbackMethod = "searchFlightFallBack")
	public List<Flight> seachFlight(FlightSearchRequest flightSearchRequest) {
		
		// Convert to LocalDateTime range for querying
		 // Convert DTO fields to parameters for repository
		LocalDateTime start = flightSearchRequest.getDepartureDate().atStartOfDay();
        LocalDateTime end = flightSearchRequest.getDepartureDate().atTime(LocalTime.MAX); 
        
		return flightRepository.findBySourceAndDestinationAndDepartureTimeBetweenAndCabinClass(
				flightSearchRequest.getSource(),
				flightSearchRequest.getDestination(),
		            start,
		            end,
		            flightSearchRequest.getCabinClass()
				);
	}
	public List<Flight> searchFlightFallBack(FlightSearchRequest requestFallback, Throwable t){
		System.out.println("Fallback is triggered :" + t.getMessage());
		Flight fallbackFlight = new Flight();
		fallbackFlight.setSource(requestFallback.getSource());
		fallbackFlight.setDestination(requestFallback.getDestination());
		fallbackFlight.setCabinClass(requestFallback.getCabinClass());
        fallbackFlight.setDepartureTime(requestFallback.getDepartureDate().atStartOfDay());
        fallbackFlight.setArrivalTime(requestFallback.getDepartureDate().atTime(23, 59));
        
        fallbackFlight.setAirline("N/A");
        fallbackFlight.setPrice(0.0);
        fallbackFlight.setSource("Unknown");
        fallbackFlight.setCabinClass("N/A");
        
		return List.of(fallbackFlight);
	}
}
