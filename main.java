import java.util.*;

public class main {

    public static void main(String[] args) {

        ArrayList<Flight> flights = new ArrayList<>();
        ArrayList<Passenger> passengers = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        FlightProvider fp = new FlightProvider();
        FlightBooking fb = new FlightBooking();

        while (true) {

            System.out.println("\n===== FLIGHT RESERVATION SYSTEM =====");
            System.out.println("1. Admin");
            System.out.println("2. Passenger");
            System.out.println("3. Exit");
            System.out.println("----------------------");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    int option;

                    do {
                        System.out.println("----------------------");
                        System.out.println("\n1. Add Flight");
                        System.out.println("2. View Flights");
                        System.out.println("3. View Bookings");
                        System.out.println("4. Back");
                        System.out.println("----------------------");

                        option = sc.nextInt();

                        switch (option) {

                            case 1:
                                fp.addFlight(flights, sc);
                                break;

                            case 2:
                                fp.viewFlights(flights);
                                break;

                            case 3:
                                fp.viewPassengers(passengers);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                    } while (option != 4);

                    break;

                case 2:

                    do {
                        System.out.println("----------------------");
                        System.out.println("\n1. View Flights");
                        System.out.println("2. Book Ticket");
                        System.out.println("3. Cancel Ticket");
                        System.out.println("4. Back");
                        System.out.println("----------------------");
                        option = sc.nextInt();

                        switch (option) {

                            case 1:
                                fp.viewFlights(flights);
                                break;

                            case 2:
                                fb.bookFlight(passengers, sc);
                                break;

                            case 3:
                                fb.cancelBooking(passengers, sc);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                    } while (option != 4);

                    break;

                case 3:
                    System.out.println("Thank You");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }
}