package busapp;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.InputStreamReader;


class Admin{
    
    public static HashMap<Short, Bus> busData = new HashMap<>();

    public void admin()throws IOException{

            byte MainChoice = 0;
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        do{
            System.out.println("\n==============================");
            System.out.println(" BUS TICKET BOOKING SYSTEM ");
            System.out.println("==============================\n");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Exit \n");

            System.out.print("Enter your Choice : ");
            MainChoice = Byte.parseByte(br.readLine());

            switch(MainChoice){
                case 1:
                    adminMenu(br);
                    break;

                case 2:
                    new User().userMenu(br);
                    break;

                case 3:
                    System.out.println("\n---------- Thank you for using our Bus Ticket System! -----------");
                    break;

                default :
                    System.out.println("Invalid Choice!");
            }

            
        }while(MainChoice != 3);
    }

// Admin Menu Method

    public void adminMenu(BufferedReader br )throws IOException{

         byte adminChoice;
        do{
            System.out.println("\n==============================");
            System.out.println("          Admin Panel           ");
            System.out.println("==============================\n");
            System.out.println("1. Add Bus");
            System.out.println("2. View All Buses");
            System.out.println("3. Update Bus");
            System.out.println("4. Delete Bus");
            System.out.println("5. View All Bookings");
            System.out.println("6. Logout\n");

            System.out.print("Enter your Choice : ");
            adminChoice = Byte.parseByte(br.readLine());

            switch(adminChoice){
                case 1:
                    addBus(br);
                    break;
                
                case 2:
                    viewAllBuses(br);
                    break;

                case 3:
                    updateBus(br);
                    break;

                case 4:
                    deleteBus(br);
                    break;

                case 5:
                    new Booking().viewAllBooking(br);
                    break;

                case 6:
                    System.out.println("Logout successful. Admin session closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    break;

            }
        }while(adminChoice != 6);
    }

    public void addBus(BufferedReader br)throws IOException{

        System.out.println("------ Add Buses ------\n");

        System.out.print("Enter Bus ID : ");
        short busID = Short.parseShort(br.readLine());

        
        if(busData.containsKey(busID)){
                System.out.println("This Bus ID Already Exits!");
        }else{
            System.out.print("Enter Bus Name : ");
            String busName = br.readLine();

            System.out.print("Enter source : ");
            String source = br.readLine();

            System.out.print("Enter Destination : ");
            String destination = br.readLine();

            System.out.print("Enter total seats : ");
            short totalSeats = Short.parseShort(br.readLine());

            short availableSeats = totalSeats;

            System.out.print("Enter Price per Seat : ");
            double pricePerSeats = Double.parseDouble(br.readLine());

            System.out.print("Enter Leave time of Bus : ");
            String leaveTime = br.readLine();
        
            Bus bus = new Bus(busID, busName, source, destination, totalSeats, availableSeats, pricePerSeats, leaveTime);
            busData.put(busID, bus);

            System.out.println(busName +"Bus Added successfully!");
        }

    }

    
    public void viewAllBuses(BufferedReader br) {
        if (busData.isEmpty()) {
            System.out.println("No Buses Available!");
        } else {

            System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");
            System.out.printf("| %-6s | %-20s | %-10s | %-10s | %-10s | %-10s | %-14s | %-14s |\n",
                    "BusID", "Bus Name", "From", "To", "Time", "TotalSeats", "AvailableSeats", "PricePerSeats");
            System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");

            for (Bus bus : busData.values()) {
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

            System.out.println("+--------+----------------------+------------+------------+------------+------------+----------------+----------------+");
        }
    }



    public void updateBus(BufferedReader br)throws IOException{
        
        if(busData.isEmpty()){
            System.out.println("No Buses Available to Update!");
        }else{
            System.out.println("------ Update Bus ------\n");

            System.out.print("Enter Bus ID to Update : ");
            short busID = Short.parseShort(br.readLine());

            if(busData.containsKey(busID)){
                Bus bus = busData.get(busID); // get(busID) → gives you the value stored with that key -> 101 -> bus object{bus name , source,etc.}

                System.out.print("Enter new Bus Name (current: " + bus.busName + "): ");
                String busName = br.readLine();
                if(!busName.isEmpty()) bus.busName = busName;

                System.out.print("Enter new Source (current: " + bus.source + "): ");
                String source = br.readLine();
                if(!source.isEmpty()) bus.source = source;

                System.out.print("Enter new Destination (current: " + bus.destination + "): ");
                String destination = br.readLine();
                if(!destination.isEmpty()) bus.destination = destination;

                System.out.print("Enter new Total Seats (current: " + bus.totalSeats + "): ");
                String totalSeatsInput = br.readLine();
                if(!totalSeatsInput.isEmpty()) bus.totalSeats = Byte.parseByte(totalSeatsInput);

                System.out.print("Enter new Price Per Seat (current: " + bus.pricePerSeats + "): ");
                String priceInput = br.readLine();
                if(!priceInput.isEmpty()) bus.pricePerSeats = Double.parseDouble(priceInput);

                System.out.print("Enter new Leave Time (current: " + bus.leaveTime + "): ");
                String leaveTime = br.readLine();
                if(!leaveTime.isEmpty()) bus.leaveTime = leaveTime;

                busData.put(busID, bus);
                System.out.println("Bus details updated successfully!");
            }else{
                System.out.println("Bus with ID " + busID + " does not exist!");
            }
        }
    }

    public void deleteBus(BufferedReader br)throws IOException{
            
        if(busData.isEmpty()){
            System.out.println("No Buses Available to Delete!");
        }else{

            System.out.println("------ Delete Bus ------\n");

            System.out.print("Enter Bus ID which you want to Delete : ");
            short busID = Short.parseShort(br.readLine());

            if(busData.containsKey(busID)){
                busData.remove(busID);
                System.out.println("Bus ID "+busID+" Deleted Successfully!");
            }else{
                System.out.println("Bus with ID " + busID + " does not exist!");
            }
        }
    }

}
