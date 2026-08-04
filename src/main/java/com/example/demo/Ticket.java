package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "ticket")
public class Ticket {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "ticket_id")
private Integer ticketId;

private String passengername;
@Column(name = "bus_number")
private String busNumber;

@Column(name = "bus_name")
private String busName;

@Column(name = "source_station")
private String sourceStation;

@Column(name = "destination_station")
private String destinationStation;

@Column(name = "departure_time")
private String departureTime;

@Column(name = "arrival_time")
private String arrivalTime;

private Double fare;

private Integer seats;

private String email;

public Ticket() {
}

public Integer getTicketId() {
    return ticketId;
}

public void setTicketId(Integer ticketId) {
    this.ticketId = ticketId;
}

public String getPassengername() {
    return passengername;
}

public void setPassengername(String passengername) {
    this.passengername = passengername;
}

public String getBusNumber() {
    return busNumber;
}

public void setBusNumber(String busNumber) {
    this.busNumber = busNumber;
}

public String getBusName() {
    return busName;
}

public void setBusName(String busName) {
    this.busName = busName;
}

public String getSourceStation() {
    return sourceStation;
}

public void setSourceStation(String sourceStation) {
    this.sourceStation = sourceStation;
}

public String getDestinationStation() {
    return destinationStation;
}

public void setDestinationStation(String destinationStation) {
    this.destinationStation = destinationStation;
}

public String getDepartureTime() {
    return departureTime;
}

public void setDepartureTime(String departureTime) {
    this.departureTime = departureTime;
}

public String getArrivalTime() {
    return arrivalTime;
}

public void setArrivalTime(String arrivalTime) {
    this.arrivalTime = arrivalTime;
}

public Double getFare() {
    return fare;
}

public void setFare(Double fare) {
    this.fare = fare;
}

public Integer getSeats() {
    return seats;
}

public void setSeats(Integer seats) {
    this.seats = seats;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}


}
