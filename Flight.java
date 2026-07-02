public class Flight {

    private int flightId;
    private String flightName;
    private String startingfrom;
    private String destination;
    private int ticketprice;

    public Flight(int flightId, String flightName, String startingfrom, String destination, int ticketprice) {

        this.flightId = flightId;
        this.flightName = flightName;
        this.startingfrom = startingfrom;
        this.destination = destination;
        this.ticketprice = ticketprice;
    }

    public int getFlightId() {
        return flightId;
    }

    public void viewFlight() {

        System.out.println("---------------------------");
        System.out.println("Flight ID : " + flightId);
        System.out.println("Flight Name : " + flightName);
        System.out.println("Source : " + startingfrom);
        System.out.println("Destination : " + destination);
        System.out.println("Fare : " + ticketprice);
        System.out.println("---------------------------");
    }

}
