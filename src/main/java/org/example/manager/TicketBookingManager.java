package org.example.manager;

import org.example.entities.Booking;
import org.example.entities.Cinema;
import org.example.entities.Show;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TicketBookingManager {
    // showId vs seats: row, column
    private HashMap<Integer,boolean[][]> seats=new HashMap<>();
    // showId vs free seats
    private HashMap<Integer,Integer> freeSeatsCount=new HashMap<>();
    // ticketId vs booking data
    private HashMap<String, Booking> bookings=new HashMap<>();

    public List<String> bookTicket(String ticketId, Show show,int ticketCount){
        List<String> ans=new ArrayList<>();
        Cinema cinema=show.getCinema();
        if(!seats.containsKey(show.getShowId())){
            seats.put(show.getShowId(),new boolean[cinema.getScreenRow()][cinema.getScreenColumn()]);
            freeSeatsCount.put(show.getShowId(),cinema.getScreenRow() * cinema.getScreenColumn());
        }
        if(freeSeatsCount.get(show.getShowId())<ticketCount) return ans;
        // update seats count
        freeSeatsCount.put(show.getShowId(),freeSeatsCount.get(show.getShowId())-ticketCount);

        boolean[][] showSeats=seats.get(show.getShowId());

        outer1:
        for(int row=0;row<cinema.getScreenRow();row++){
            for(int column=0;column<cinema.getScreenColumn();column++){
                ans=lockContinuousSeats(showSeats[row],column,ticketCount,row);
                if(ans.size()>0) break outer1;
            }
        }
        if(ans.size()==0){
            outer2:
            for(int row=0;row<cinema.getScreenRow();row++){
                for(int column=0;column<cinema.getScreenColumn();column++){
                    if(ticketCount<=0) break outer2;
                    if(showSeats[row][column]) continue;
                    ticketCount--;
                    showSeats[row][column]=true;
                    ans.add(row+"-"+column);
                }
            }
        }

        Booking booking=new Booking(ticketId,show.getShowId(),ans);
        bookings.put(ticketId,booking);
        return ans;
    }

    private List<String> lockContinuousSeats(boolean[] bookedSeats,int start,int seatsCount,int row){
        List<String> booked=new ArrayList<>();
        if(start+seatsCount>bookedSeats.length) return booked;
        boolean hasSeats=true;
        for(int i=0;i<start+seatsCount;i++){
            if(bookedSeats[i]) hasSeats=false;
        }
        if(!hasSeats) return booked;
        for(int i=start;i<start+seatsCount;i++){
            bookedSeats[i]=true;
            booked.add(row+"-"+i);
        }
        return booked;
    }

    public boolean cancelTicket(String ticketId){
        if(ticketId==null) return false;
        Booking booking=bookings.get(ticketId);
        if(booking==null || booking.getBookingStatus()==1) return false;
        boolean[][] booked=seats.get(booking.getShowId());
        if(booked==null) return false;
        booking.setBookingStatus(1);
        for(String seat: booking.getSeats()){
            String[] position=seat.split("-");
            int row=Integer.parseInt(position[0]);
            int col=Integer.parseInt(position[1]);
            booked[row][col]=false;
        }
        freeSeatsCount.put(booking.getShowId(),freeSeatsCount.get(booking.getShowId())+booking.getSeats().size());
        return true;
    }

    public int getFreeSeatsCount(Show show){
        Cinema cinema=show.getCinema();
        return freeSeatsCount.getOrDefault(show.getShowId(),cinema.getScreenRow()*cinema.getScreenColumn());
    }

}
