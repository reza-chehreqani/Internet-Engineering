package ir.ac.ut.ece.ie.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import ir.ac.ut.ece.ie.FlightBabaContextConfiguration;


@WebMvcTest(FlightService.class)
@ContextConfiguration(classes = {FlightBabaContextConfiguration.class })
@AutoConfigureMockMvc
public class FlightServiceTest {

	@Autowired
	FlightService flightService;
	
    @Autowired
    private MockMvc mvc;
    
	@Test
	void flightInfoForFlightToBeijing() throws Exception {
		mvc.perform(MockMvcRequestBuilders.get("/flights/Beijing")
			      .contentType(MediaType.APPLICATION_JSON_VALUE))
			      .andExpect(MockMvcResultMatchers.status().isOk())
			      .andExpect(MockMvcResultMatchers.content().json("{from:'Tehran', to:'Beijing', availableSeats:165}"));
	}

	@Test
	void allFlights() throws Exception {
		mvc.perform(MockMvcRequestBuilders.get("/flights")
			      .contentType(MediaType.APPLICATION_JSON_VALUE))
			      .andExpect(MockMvcResultMatchers.status().isOk())
			      .andExpect(MockMvcResultMatchers.content().json(""
			      		+ "[{from:'Tehran', to:'Beijing', availableSeats:165}, "
			      		+ "{from:'Tehran', to:'Barcelona', availableSeats:66},"
			      		+ "{from:'Tehran', to:'Toronto', availableSeats:70},"
			      		+ "{from:'Tehran', to:'Paris', availableSeats:27}]"));
	}

}
