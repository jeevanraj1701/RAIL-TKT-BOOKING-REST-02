package in.jeev.rest;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.jeev.request.Passenger;
import in.jeev.request.Passenger;
import in.jeev.response.Ticket;

import in.jeev.response.Ticket;

@RestController
public class RailRestController {
	private Map<Integer, Ticket> tickets = new HashMap<>();
	
	@PostMapping(
			value = "/ticket",
			consumes = {"application/xml", "application/json"},
			produces = {"application/xml", "application/json"}
	)
	public Ticket bookTicket(@RequestBody Passenger p) {
		//logic to book ticket
		Ticket t = new Ticket();
		Random r = new Random();
		int ticketId = r.nextInt();
		t.setTicketId(ticketId);
		t.setFrom(p.getFrom());
		t.setTo(p.getTo());
		t.setTrainNo(p.getTrainNo());
		t.setTrainNo(p.getTrainNo());
		t.setTicketStatus("Confirmed");
		t.setTicketCost("15000");
		
		tickets.put(ticketId, t);
		return t;
	}
	
	@GetMapping(
			value = "/ticket/{ticketId}",
			produces = {"application/xml", "application/json"}
	)	
	public Ticket getTicket(@PathVariable Integer ticketId) {
		if(tickets.containsKey(ticketId)) {
			return tickets.get(ticketId);
		}
		return null;
	}
}
