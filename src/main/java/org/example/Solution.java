package org.example;

import org.example.entities.Booking;
import org.example.entities.Cinema;
import org.example.entities.Show;
import org.example.lister.CinemaLister;
import org.example.lister.ShowLister;
import org.example.manager.CinemaManager;
import org.example.manager.ShowManager;
import org.example.manager.TicketBookingManager;

import java.util.ArrayList;
import java.util.List;

public class Solution implements Q10MovieBookingInterface{
    private Helper10 helper;


    private CinemaManager cinemaManager;
    private ShowManager showManager;
    private TicketBookingManager bookingManager;
    private ShowLister showLister;
    private CinemaLister cinemaLister;

    public Solution(){}
    public void init(Helper10 helper) {
        this.helper=helper;
        cinemaLister=new CinemaLister();
        showLister=new ShowLister();
        cinemaManager=new CinemaManager();
        showManager=new ShowManager();
        showManager.addObserver(cinemaLister);
        showManager.addObserver(showLister);
        bookingManager=new TicketBookingManager();
    }

    public void addCinema(int cinemaId, int cityId,
                          int screenCount, int screenRow, int screenColumn) {
   cinemaManager.addCinema(cinemaId,cityId,screenCount,screenRow,screenColumn);
    }

    public void addShow(int showId, int movieId, int cinemaId,
                        int screenIndex, long startTime, long endTime) {
        Cinema cinema=cinemaManager.getCinema(cinemaId);
        showManager.addShow(showId,movieId,cinema,screenIndex,startTime,endTime);
    }

    public List<String> bookTicket(String ticketId,
                                   int showId, int ticketsCount) {
       Show show=showManager.getShow(showId);
       if(show==null) return new ArrayList<>();
       return bookingManager.bookTicket(ticketId,show,ticketsCount);
    }

    public boolean cancelTicket(String ticketId) {
        return bookingManager.cancelTicket(ticketId);
    }

    public int getFreeSeatsCount(int showId) {
       Show show=showManager.getShow(showId);
       if(show==null) return 0;
       return bookingManager.getFreeSeatsCount(show);
    }

    public List<Integer> listCinemas(int movieId, int cityId) {
        return cinemaLister.listCinemas(movieId,cityId);
    }

    public List<Integer> listShows(int movieId, int cinemaId) {
        return showLister.listShows(movieId,cinemaId);
    }

}

// uncomment below code when you are using your local code editor and
// comment it back again back when you are pasting completed solution in the online CodeZym editor
// this will help avoid unwanted compilation errors and get method autocomplete in your local code editor.

 interface Q10MovieBookingInterface{
 void init(Helper10 helper);
 void addCinema(int cinemaId, int cityId,
 int screenCount, int screenRow, int screenColumn);
 void addShow(int showId, int movieId, int cinemaId,
 int screenIndex, long startTime, long endTime);
 List<String> bookTicket(String ticketId,
 int showId, int ticketsCount);
 boolean cancelTicket(String ticketId);
 int getFreeSeatsCount(int showId);
 // returns cinemaId's of all cinemas which are running a show for given movie
 // cinemaId's are ordered in ascending order
 List<Integer> listCinemas(int movieId, int cityId);
 // returns all showId's of all shows displaying the movie in given cinema
 // showId's are ordered in ascending order
 List<Integer> listShows(int movieId, int cinemaId);

 }

 class Helper10{
 void print(String s){System.out.print(s);}
 void println(String s){print(s+"\n");}
 }
