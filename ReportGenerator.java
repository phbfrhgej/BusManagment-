import java.util.List;

public class ReportGenerator {
    public static String generateDailyBookingsReport(List<Booking> bookings) {
        if (bookings == null || bookings.isEmpty()) {
            return "No bookings available for today.";
        }
        StringBuilder report = new StringBuilder("Daily Bookings Report:\n");
        for (Booking booking : bookings) {
            report.append(booking.toString()).append("\n");
        }
        return report.toString();
    }

    public static String generateRevenueReport(List<Payment> payments) {
        if (payments == null || payments.isEmpty()) {
            return "No revenue recorded.";
        }
        double total = 0;
        for (Payment payment : payments) {
            if ("Completed".equalsIgnoreCase(payment.getPaymentStatus())) {
                total += payment.getAmount();
            }
        }
        return "Revenue Report: Total Completed Revenue = " + total;
    }

    public static String generateBusUsageReport(List<BusManager> buses) {
        if (buses == null || buses.isEmpty()) {
            return "No buses available for usage report.";
        }
        int totalCapacity = 0;
        int totalBooked = 0;
        for (BusManager bus : buses) {
            totalCapacity += bus.getCapacity();
            totalBooked += bus.getBookedSeats().size();
        }
        return "Bus Usage Report: " + totalBooked + " seats booked across " + buses.size() + " buses, total capacity " + totalCapacity + ".";
    }

    public static String generatePassengerStatistics(List<Passenger> passengers) {
        if (passengers == null || passengers.isEmpty()) {
            return "No passengers registered.";
        }
        return "Passenger Statistics: " + passengers.size() + " passenger(s) registered.";
    }
}
