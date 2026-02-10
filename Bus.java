package busapp;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;

public class Bus {

    short busID;
    String busName;
    String source;
    String destination;
    short totalSeats;
    short availableSeats;
    double pricePerSeats;
    String leaveTime;

    
    Bus(short busID, String busName, String source, String destination, short totalSeats, short availableSeats, double pricePerSeats, String leaveTime){
        this.busID = busID;
        this.busName = busName;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.pricePerSeats = pricePerSeats;
        this.leaveTime = leaveTime;
    }

   
}

    
