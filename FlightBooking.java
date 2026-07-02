import java.util.*;

public class FlightBooking {

    public void bookFlight(ArrayList<Passenger> passengers, Scanner sc) {

        sc.nextLine();

        System.out.println("Enter Passenger Name");
        String name = sc.nextLine();

        System.out.println("Enter Age");
        int age = sc.nextInt();

        System.out.println("Enter Phone");
        long phone = sc.nextLong();

        System.out.println("Enter Flight ID");
        int flightId = sc.nextInt();

        passengers.add(new Passenger(name, age, phone, flightId));

        System.out.println("Ticket Booked Successfully");

    }

    public void cancelBooking(ArrayList<Passenger> passengers, Scanner sc) {

        System.out.println("Enter Phone Number");
        long phone = sc.nextLong();

        boolean found = false;

        Iterator<Passenger> it = passengers.iterator();

        while (it.hasNext()) {

            Passenger p = it.next();

            if (p.getPhone() == phone) {

                it.remove();
                found = true;

                System.out.println("Booking Cancelled");
                break;
            }

        }

        if (!found) {
            System.out.println("Booking Not Found");
        }

    }

}
