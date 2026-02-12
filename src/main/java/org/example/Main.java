package org.example;

public class Main {
    public static void main(String[] args) {

        Solution obj = new Solution();
        Helper10 helper = new Helper10();
        obj.init(helper);

        obj.addCinema(0, 0, 1, 1, 3);
        obj.addCinema(1, 0, 1, 2, 3);

        obj.addShow(0,
                0,
                1, 0,
                1771106400000L, 1771111800000L);

        System.out.println(obj.listCinemas(0, 0));

        obj.addShow(1,
                0,
                1, 0,
                1771020000000L, 1771025400000L);

        System.out.println(obj.listCinemas(0, 0));

        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.bookTicket("tkt-2", 1, 2));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.cancelTicket("tkt-2"));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.bookTicket("tkt-3", 1, 5));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.cancelTicket("tkt-3"));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.bookTicket("tkt-4", 0, 1));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.cancelTicket("tkt-4"));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.bookTicket("tkt-5", 0, 2));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.cancelTicket("tkt-5"));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.bookTicket("tkt-6", 0, 3));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.cancelTicket("tkt-6"));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.bookTicket("tkt-7", 1, 6));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.cancelTicket("tkt-7"));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.bookTicket("tkt-8", 1, 1));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.bookTicket("tkt-9", 0, 2));
        System.out.println(obj.getFreeSeatsCount(0));
        System.out.println(obj.getFreeSeatsCount(1));

        System.out.println(obj.bookTicket("tkt-10", 1, 2));
        System.out.println(obj.getFreeSeatsCount(1));
        System.out.println(obj.getFreeSeatsCount(0));

        System.out.println(obj.bookTicket("tkt-11", 0, 3));
    }
}