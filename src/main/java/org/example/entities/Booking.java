package org.example.entities;

import java.util.List;

public class Booking {
    private String ticketId;
    private int showId,bookingStatus=0;
    private List<String> seats;

    public Booking(String ticketId,int showId,List<String> seats){
        this.ticketId=ticketId;
        this.showId=showId;
        this.seats=seats;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(int bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public List<String> getSeats() {
        return seats;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }
}
