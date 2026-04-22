import java.time.LocalDate;

public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Ticket ticket;
    private LocalDate bookingDate;
    private String status;

    public Booking() {
        this.bookingId = "";
        this.passenger = null;
        this.ticket = null;
        this.bookingDate = LocalDate.now();
        this.status = "Pending";
    }

    public Booking(String bookingId, Passenger passenger, Ticket ticket, LocalDate bookingDate, String status) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.ticket = ticket;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void confirmBooking() {
        this.status = "Confirmed";
    }

    public void cancelBooking() {
        this.status = "Cancelled";
    }

    @Override
    public String toString() {
        return "Booking{" +
                "ID='" + bookingId + '\'' +
                ", Passenger='" + (passenger != null ? passenger.getName() : "None") + '\'' +
                ", Ticket='" + (ticket != null ? ticket.getTicketId() : "None") + '\'' +
                ", Date='" + bookingDate + '\'' +
                ", Status='" + status + '\'' +
                '}';
    }
}
