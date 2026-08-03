package ir.ac.ut.ece.ie.repository;

import java.util.Collection;
import java.util.HashMap;

public class FlightRepository {
	private static FlightRepository instance;
	
	HashMap<String, FlightInfo> flights;
	private FlightRepository() {
		flights = new HashMap<String, FlightInfo>();
		FlightInfo fi = new FlightInfo();
		fi.setFrom("Tehran");
		fi.setTo("Beijing");
		fi.setAvailableSeats(165);
		flights.put("Beijing", fi);
		
		fi = new FlightInfo();
		fi.setFrom("Tehran");
		fi.setTo("Toronto");
		fi.setAvailableSeats(70);
		flights.put("Toronto", fi);
		
		fi = new FlightInfo();
		fi.setFrom("Tehran");
		fi.setTo("Barcelona");
		fi.setAvailableSeats(66);
		flights.put("Barcelona", fi);

		fi = new FlightInfo();
		fi.setFrom("Tehran");
		fi.setTo("Paris");
		fi.setAvailableSeats(27);
		flights.put("Paris", fi);
	}
	
	public static FlightRepository getInstance() {
		if (instance == null)
			instance = new FlightRepository();
		return instance;
	}
	
	public FlightInfo getAvailableSeats(String name) {
		return flights.get(name);
	}
	
	public void updateAvailableSeats(String name, int value) {
		FlightInfo flightInfo = flights.get(name);
		flightInfo.setAvailableSeats(flightInfo.getAvailableSeats() - value);
	}

	public Collection<FlightInfo> getFlights() {
		return flights.values();
	}
	
}
