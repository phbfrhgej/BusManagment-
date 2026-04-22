public class Ticket {
    private String ticketId;
    private Passenger passenger;
    private BusManager bus;
    private int seatNumber;
    private double price;

    public Ticket() {
        this.ticketId = "";
        this.passenger = null;
        this.bus = null;
        this.seatNumber = 0;
        this.price = 0.0;
    }

    public Ticket(String ticketId, Passenger passenger, BusManager bus, int seatNumber, double price) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.bus = bus;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public BusManager getBus() {
        return bus;
    }

    public void setBus(BusManager bus) {
        this.bus = bus;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double calculateTicketPrice(double baseFare, double distance) {
        return bus == null ? 0.0 : bus.calculateFare(baseFare, distance);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ID='" + ticketId + '\'' +
                ", Passenger='" + (passenger != null ? passenger.getName() : "None") + '\'' +
                ", Bus='" + (bus != null ? bus.getBusNumber() : "None") + '\'' +
                ", Seat=" + seatNumber +
                ", Price=" + price +
                '}';
    }
}
