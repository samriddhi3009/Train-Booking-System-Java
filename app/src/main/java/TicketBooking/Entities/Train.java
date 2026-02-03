package TicketBooking.Entities;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Train {

    @JsonProperty("train_id")
    private String trainId;

    @JsonProperty("train_no")
    private String trainNo;

    private List<List<Integer>> seats;

    private List<String> stations;

    @JsonProperty("station_times")
    private Map<String, String> stationTimes;

    public Train() {}

    public Train(String trainId, String trainNo, List<List<Integer>> seats, Map<String, String> stationTimes, List<String> stations) {
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.seats = seats;
        this.stationTimes = stationTimes;
        this.stations = stations;
    }

    // Getters
    public String getTrainId() { return trainId; }
    public String getTrainNo() { return trainNo; }
    public List<List<Integer>> getSeats() { return seats; }
    public List<String> getStations() { return stations; }
    public Map<String, String> getStationTimes() { return stationTimes; }

    // Setters
    public void setTrainId(String trainId) { this.trainId = trainId; }
    public void setTrainNo(String trainNo) { this.trainNo = trainNo; }
    public void setSeats(List<List<Integer>> seats) { this.seats = seats; }
    public void setStations(List<String> stations) { this.stations = stations; }
    public void setStationTimes(Map<String, String> stationTimes) { this.stationTimes = stationTimes; }
}