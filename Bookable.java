public interface Bookable {
    boolean bookSeat(String passengerId, int seatNumber);
    boolean cancelBooking(String ticketId);
    double calculateFare(double baseFare, double distance);
}
