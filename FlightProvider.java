import java.util.*;

public class FlightProvider {

    public void addFlight(ArrayList<Flight> flights, Scanner sc) {

        System.out.println("Enter Flight ID");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter Flight Name");
        String name = sc.nextLine();

        System.out.println("Enter Source");
        String startingfrom = sc.nextLine();

        System.out.println("Enter Destination");
        String destination = sc.nextLine();

        System.out.println("Enter Fare");
        int ticketprice = sc.nextInt();

        flights.add(new Flight(id, name, startingfrom, destination, ticketprice));

        System.out.println("Flight Added Successfully");

    }

    public void viewFlights(ArrayList<Flight> flights) {

        if (flights.isEmpty()) {

            System.out.println("No Flights Available");
            return;
        }

        for (Flight f : flights) {
            f.viewFlight();
        }

    }

    public void viewPassengers(ArrayList<Passenger> passengers) {

        if (passengers.isEmpty()) {

            System.out.println("No Bookings");
            return;
        }

        for (Passenger p : passengers) {
            p.viewPassenger();
        }

    }

}
