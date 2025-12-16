package com.micros.flights_service.service;

import java.util.List;

import com.micros.flights_service.model.Flight;
import com.micros.flights_service.model.FlightSearchRequest;
import com.micros.flights_service.util.Response;

public interface FlightService {
	Response addFlight(Flight flight);
	List<Flight> list();
	Flight getFlightById(Long id);
	List<Flight> seachFlight(FlightSearchRequest flightSearchRequest);
}
