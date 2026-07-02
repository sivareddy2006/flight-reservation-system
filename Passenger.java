public class Passenger {

    private String name;
    private int age;
    private long phone;
    private int flightId;

    public Passenger(String name, int age, long phone, int flightId) {

        this.name = name;
        this.age = age;
        this.phone = phone;
        this.flightId = flightId;
    }

    public int getFlightId() {
        return flightId;
    }

    public long getPhone() {
        return phone;
    }

    public void viewPassenger() {

        System.out.println("----------------------");
        System.out.println("Passenger : " + name);
        System.out.println("Age : " + age);
        System.out.println("Phone : " + phone);
        System.out.println("Flight ID : " + flightId);
        System.out.println("----------------------");

    }

}
