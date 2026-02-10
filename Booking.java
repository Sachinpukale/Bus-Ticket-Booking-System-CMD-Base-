package busapp;

import java.io.BufferedReader;
import java.util.HashMap;

public class Booking {
    
    String ticketID;
    String passengerName;
    short busID;
    String bookedBusName;
    String selectedSource;
    String selectedDestination;
    byte seats;
    double pricePerSeats;
    double totalSeatsAmount; 

    public static HashMap<String, Booking> bookingData = new HashMap<>();

    Booking() { } 

    Booking(String ticketID, String passengerName, short busID, String bookedBusName, String selectedSource, String selectedDestination, byte seats, double pricePerSeats, double totalSeatsAmount){
        this.ticketID = ticketID;
        this.passengerName = passengerName;
        this.busID = busID;
        this.bookedBusName = bookedBusName;
        this.selectedSource = selectedSource;
        this.selectedDestination = selectedDestination;
        this.seats = seats;
        this.pricePerSeats = pricePerSeats;
        this.totalSeatsAmount = totalSeatsAmount;
    }


    public void viewAllBooking(BufferedReader br){

        int count = 0;

        if(bookingData.isEmpty()){
            System.out.println("No one has Booked Tickets Yet!");
        }else{
            System.out.println("\n--------- Booked Tickets Details ---------\n");

            for(Booking booked : bookingData.values()){

                System.out.println("\n========== "+count++ +" Ticket Details ==========\n");
                System.out.println(" Ticket ID      : " + booked.ticketID);
                System.out.println(" Passanger Name : " + booked.passengerName);
                System.out.println(" Bus ID         : " + booked.busID);
                System.out.println(" Bus Name       : " + booked.bookedBusName); 
                System.out.println(" Route          : " + booked.selectedSource + " -> " + booked.selectedDestination);
                System.out.println(" Seats Booked   : " + booked.seats);
                System.out.println(" Price Per Seats: " + booked.pricePerSeats);
                System.out.println(" Total Amount   : " + booked.totalSeatsAmount);
                System.out.println("\n=================================================\n");
            }

        }
    }

    
}
