package com.micros.flights_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micros.flights_service.model.Flight;
import com.micros.flights_service.model.FlightSearchRequest;
import com.micros.flights_service.service.FlightService;
import com.micros.flights_service.util.Response;

@RestController
@RequestMapping("flight")
public class FlightController {

	@Autowired
	private FlightService flightService;
	
	ResponseEntity responseObj = null;
	
	@GetMapping("health")
	public String getHealthCheck() {
		return "flight booking microservices application running good";
	}
	@PostMapping("add-flight")
	public ResponseEntity addFlight(@RequestBody Flight flight) {
		Response response = flightService.addFlight(flight);
		return new ResponseEntity(response,response.getOperation()? HttpStatus.CREATED : HttpStatus.BAD_REQUEST);
	}
	@GetMapping("list-flight")
	public ResponseEntity<List<Flight>> listFlights(){
		List<Flight> flights = flightService.list();
		return new ResponseEntity(flights, HttpStatus.OK);
	}
	@GetMapping("get-flightBy/{id}")
	public ResponseEntity getFlightBy(@PathVariable Long id) {
		try {
			Flight flightById = flightService.getFlightById(id);
			responseObj = new ResponseEntity(flightById, HttpStatus.OK); 
		}catch(Exception e) {
			Response response = new Response();
			response.setMessage(e.getMessage() + " flight is not found right now please try again");
			response.setOperation(false);
			response.setStatusCode(500);
			responseObj = new ResponseEntity(response, HttpStatus.OK);
		}
		return responseObj;
	}
	@PostMapping("/search")
    public ResponseEntity<List<Flight>> searchFlights(@RequestBody FlightSearchRequest flightSearchRequest) {
        List<Flight> result = flightService.seachFlight(flightSearchRequest);
        return ResponseEntity.ok(result);
    }
	
}
