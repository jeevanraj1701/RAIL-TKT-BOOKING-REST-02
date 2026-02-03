package in.jeev.response;

import lombok.Data;

@Data
public class Ticket {
	private Integer ticketId;
	private String from;
	private String to;
	private String trainNo;
	private String ticketCost;
	private String ticketStatus;
}
