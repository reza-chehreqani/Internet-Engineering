package ir.ac.ut.ece.ie.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ir.ac.ut.ece.ie.domainlogic.FlightManager;
import ir.ac.ut.ece.ie.repository.FlightInfo;
import ir.ac.ut.ece.ie.repository.FlightRepository;

@RestController
@RequestMapping("/flights")
public class FlightService {
	
	@Autowired
	FlightManager flightManager;

	@GetMapping(value = "/{destination}", 
			produces = MediaType.APPLICATION_JSON_VALUE)
	public FlightInfo getAvailableSeats(@PathVariable(value = "destination") String destination) {
		//Validation is required
		return FlightRepository.getInstance().getAvailableSeats(destination);
	}

	@GetMapping(value = "", 
			produces = MediaType.APPLICATION_JSON_VALUE)
	public Collection<FlightInfo> getflights() {
		//Validation is required
		return FlightRepository.getInstance().getFlights();
	}

}
