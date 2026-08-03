package ir.ac.ut.ece.ie.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ir.ac.ut.ece.ie.domainlogic.FlightManager;
import ir.ac.ut.ece.ie.repository.TicketInfo;

@RestController
@RequestMapping("/reservations")
public class ReservationService {

	@Autowired
	FlightManager flightManager;

	@PostMapping
	public TicketInfo bookTheFlight(
			@RequestBody BookingRequestInfo requestInfo) {
		//Validation is required
		TicketInfo ticketInfo = flightManager.bookFlight(
				requestInfo.getDestination(), requestInfo.getNumberOfTickets());
		ticketInfo.setFirstName(requestInfo.getFirstName());
		ticketInfo.setLastName(requestInfo.getLastName());
    	return ticketInfo;
	}
}
