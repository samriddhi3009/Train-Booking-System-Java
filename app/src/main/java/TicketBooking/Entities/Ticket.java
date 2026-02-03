package TicketBooking.Entities;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Ticket {
    
    @JsonProperty("ticket_id")
    private String ticketId;

    @JsonProperty("user_id")
    private String userId;

    private String source;
    private String destination;

    @JsonProperty("date_of_travel")
    private String dateOfTravel; // Correcting the typo from "dateOfTrvavel"

    private Train train;

    // Default constructor is mandatory for Jackson
    public Ticket() {}
    public String getDateOfTrvavel() {
        return dateOfTravel;
    }
    public String getDestination() {
        return destination;
    }
    public String getSource() {
        return source;
    }
    public String getTicketId() {
        return ticketId;
    }
    public Train getTrain() {
        return train;
    }
    public String getUserId() {
        return userId;
    }
    public void setDateOfTrvavel(String dateOfTrvavel) {
        this.dateOfTravel = dateOfTrvavel;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public void setSource(String source) {
        this.source = source;
    }
    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }
    public void setTrain(Train train) {
        this.train = train;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    


    public String TicketInfo() {
        return String.format("Ticket ID: %s belongs to User %s from %s to %s on %s", ticketId, userId, source, destination, dateOfTravel);
    }
}
