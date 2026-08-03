package ir.ac.ut.ece.ie.domainlogic;

import org.apache.commons.lang.RandomStringUtils;
import org.springframework.stereotype.Component;

import ir.ac.ut.ece.ie.repository.FlightRepository;
import ir.ac.ut.ece.ie.repository.TicketInfo;

@Component
public class FlightManager {
	
	public TicketInfo bookFlight(String destination, Integer numberOfTickets) {
		TicketInfo result = new TicketInfo();
		result.setDestination(destination);
		result.setNumberOfSeats(numberOfTickets);
		result.setSequenceID(RandomStringUtils.randomAlphabetic(10));
		FlightRepository.getInstance().updateAvailableSeats(destination, numberOfTickets);
		return result;
	}
	
}
