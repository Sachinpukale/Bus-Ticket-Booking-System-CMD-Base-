package busapp;

import java.io.BufferedReader;
import java.io.IOException;


public class User {
    
    byte userChoice;
    Short ticketCounter = 100;

//User Menu Method.

    public void userMenu(BufferedReader br)throws IOException{

        do{
            System.out.println("---------------- USER PANEL ----------------\n");
            System.out.println("1. Search Bus");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Logout\n");

            System.out.print("Enter Your Choice : ");
            userChoice = Byte.parseByte(br.readLine());

            switch(userChoice){
                case 1:
                    searchBus(br);
                    break;

               case 2:
                    bookTicket(br);
                    break;    

                case 3: 
                    viewTicket(br);
                    break;
                
                case 4: 
                    cancel(br);
                    break;

                case 5: 
                    System.out.println("You have been logged out. Safe travels!"); 
                    break; 

                default:
                    System.out.println("Invalid Choice");
                    break; 
            }
        }while(userChoice != 5);
        
    }

//Bus Searching Method.
    public void searchBus(BufferedReader br)throws IOException {
        if (Admin.busData.isEmpty()) {
            System.out.println("\nNo Buses Available!\n");
        } else {

            System.out.println("\n======== Search Buses =========\n");

            System.out.print("Enter Source : ");
            String userSource = br.readLine();

            System.out.print("Enter Destination : ");
            String userDestination = br.readLine();

            boolean routeFound = false;

            // 1st LOOP → Check route exists or not
            for (Bus bus : Admin.busData.values()) {
                if (bus.source.equalsIgnoreCase(userSource) &&
                    bus.destination.equalsIgnoreCase(userDestination)) {
                    routeFound = true;
                    break;
                }
            }

            // If no bus found → exit immediately
            if (!routeFound) {
                System.out.println("\nNo buses found for this route!\n");
                return;
            }

            System.out.println("\nAvailable Buses from " + userSource + " to " + userDestination + " :\n");

            System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");
            System.out.printf("| %-6s | %-20s | %-10s | %-10s | %-10s | %-10s | %-14s | %-14s |\n",
                    "BusID", "Bus Name", "From", "To", "Time", "TotalSeats", "AvailableSeats", "PricePerSeats");
            System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");

            for (Bus bus : Admin.busData.values()) {

                if (bus.source.equalsIgnoreCase(userSource) && bus.destination.equalsIgnoreCase(userDestination)) {

                    System.out.printf("| %-6d | %-20s | %-10s | %-10s | %-10s | %-10d | %-14d | %-14.2f |\n",
                            bus.busID,
                            bus.busName,
                            bus.source,
                            bus.destination,
                            bus.leaveTime,
                            bus.totalSeats,
                            bus.availableSeats,
                            bus.pricePerSeats);
                }
            }

            System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");

        }
    }



//Ticket Booking.
    public void bookTicket(BufferedReader br)throws IOException{
        System.out.println("\n============ Book Ticket =============\n");

        System.out.print("Enter Source : ");
        String userSource = br.readLine();

        System.out.print("Enter Destination : ");
        String userDestination = br.readLine();

        boolean routeFound = false;

        // Check route exists or not
        for (Bus bus : Admin.busData.values()) {
            if (bus.source.equalsIgnoreCase(userSource) &&
                bus.destination.equalsIgnoreCase(userDestination)) {
                routeFound = true;
                break;
            }
        }

        // If no bus found → exit immediately
        if (!routeFound) {
            System.out.println("\nNo buses found for this route!, That's why you cannot Book Tickets\n");
            return;
        }

        System.out.println("\nAvailable Buses from " + userSource + " --> " + userDestination + " :\n");

        System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");
        System.out.printf("| %-6s | %-20s | %-10s | %-10s | %-10s | %-10s | %-14s | %-14s |\n",
                "BusID", "Bus Name", "From", "To", "Time", "TotalSeats", "AvailableSeats", "PricePerSeats");
        System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");

        for (Bus bus : Admin.busData.values()) {

            if (bus.source.equalsIgnoreCase(userSource) && bus.destination.equalsIgnoreCase(userDestination)) {

                System.out.printf("| %-6d | %-20s | %-10s | %-10s | %-10s | %-10d | %-14d | %-14.2f |\n",
                        bus.busID,
                        bus.busName,
                        bus.source,
                        bus.destination,
                        bus.leaveTime,
                        bus.totalSeats,
                        bus.availableSeats,
                        bus.pricePerSeats);
            }
        }

        System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");
        
        // **ASK USER FOR BUS ID**
        System.out.print("\nEnter BusID to Book Ticket : ");
        short chosenID = Short.parseShort(br.readLine());

        Bus selectedBus = Admin.busData.get(chosenID);

        if (!selectedBus.source.equalsIgnoreCase(userSource) || !selectedBus.destination.equalsIgnoreCase(userDestination)) {
            System.out.println("This BusID does NOT match your selected route!");
            return;
        }
        // **CHECK AVAILABLE SEATS**
        if (selectedBus.availableSeats == 0) {
            System.out.println("No seats available!");
            return;
        }

        System.out.print("Enter Passanger Name : ");
        String passengerName = br.readLine();

        System.out.print("How many seats you want to book? : ");
        byte seats = Byte.parseByte(br.readLine());

        if (seats <= 0) {
            System.out.println("Invalid seat count!");
            return;
        }

        if (seats > selectedBus.availableSeats) {
            System.out.println("Only " + selectedBus.availableSeats + " seats are available!");
            return;
        }

        // CALCULATE ALL SEATS PRICE
        double totalSeatsAmount = seats * selectedBus.pricePerSeats;

        // UPDATE AVAILABLE SEATS
        selectedBus.availableSeats -= seats;

        // GENERATE TICKET
        String ticketID = "Tk" + ticketCounter++;

        Booking ticket = new Booking(ticketID, passengerName, selectedBus.busID, selectedBus.busName, selectedBus.source, selectedBus.destination, seats, selectedBus.pricePerSeats, totalSeatsAmount);

        Booking.bookingData.put(ticketID, ticket);

        System.out.println("Note: Please Remember your Ticket ID. It will be needed for checking your booking or cancelling the ticket.\n");

        System.out.println("\n========== Ticket Booked Successfully ==========\n");
        System.out.println(" Ticket ID      : " + ticketID);
        System.out.println(" Your Name      : " + passengerName);
        System.out.println("\n=================================================\n");
    }



    //View Ticket 
    public void viewTicket(BufferedReader br)throws IOException{
        
        if(Booking.bookingData.isEmpty()){
            System.out.println("You Not Booked Ticket Yet..!");
        }else{
            System.out.println("\n=============== See Your Ticket Details ===============\n");

            System.out.print("Enter Your Ticket ID : ");
            String ticketID = br.readLine();

            if(Booking.bookingData.containsKey(ticketID)){
                Booking bookingDetails = Booking.bookingData.get(ticketID);

                System.out.println("\n========== Ticket Details ==========\n");
                System.out.println(" Ticket ID      : " + bookingDetails.ticketID);
                System.out.println(" Your Name      : " + bookingDetails.passengerName);
                System.out.println(" Bus ID         : " + bookingDetails.busID);
                System.out.println(" Bus Name       : " + bookingDetails.bookedBusName); 
                System.out.println(" Route          : " + bookingDetails.selectedSource + " -> " + bookingDetails.selectedDestination);
                System.out.println(" Seats Booked   : " + bookingDetails.seats);
                System.out.println(" Price Per Seats: " + bookingDetails.pricePerSeats);
                System.out.println(" Total Amount   : " + bookingDetails.totalSeatsAmount);
                System.out.println("\n====================================\n");
            }else{
                System.out.println("\nTicket Not Found..!");
            }
        }
        
    }


    //cancel 
    public void cancel(BufferedReader br)throws IOException{
        if(Booking.bookingData.isEmpty()){
            System.out.println("You Not Booked Ticket Yet..!");
        }else{
            System.out.println("\n=============== Cancel Booked Ticket  ===============\n");

            System.out.print("Enter Your Ticket ID : ");
            String ticketID = br.readLine();

            // Check ticket exists or not
            if (!Booking.bookingData.containsKey(ticketID)) {
                System.out.println("\nNo booking found for this Ticket ID!\n");
                return;
            }

            Booking chectTicket = Booking.bookingData.get(ticketID);
            Bus bus = Admin.busData.get(chectTicket.busID);

            // Show ticket summary
            System.out.println("\nTicket Found!");
            System.out.println("Bus Name        : " + bus.busName);
            System.out.println("Route           : " + bus.source + " to " + bus.destination);
            System.out.println("Seats Booked    : " + chectTicket.seats);
            System.out.println("Total Amount    : " + chectTicket.totalSeatsAmount);

            // Add seats back
            bus.availableSeats += chectTicket.seats;

            // Remove ticket
            Booking.bookingData.remove(ticketID);

            System.out.println("\nTicket Cancelled Successfully!");
            System.out.println("Your seat(s) have been released.\n");
        }
    }

}
