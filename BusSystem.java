import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class BusSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<BusManager> buses = new ArrayList<>();
        List<Passenger> passengers = new ArrayList<>();
        List<Route> routes = new ArrayList<>();
        List<Booking> bookings = new ArrayList<>();
        List<Payment> payments = new ArrayList<>();
        Set<String> busIds = new HashSet<>();
        Set<String> passengerIds = new HashSet<>();
        Set<String> routeIds = new HashSet<>();
        Set<String> bookingIds = new HashSet<>();
        Set<String> ticketIds = new HashSet<>();

        System.out.println("=== Advanced Bus Management System ===");

        String busType = promptBusType(scanner);
        String vehicleId = promptUniqueId(scanner, "Vehicle ID", busIds);
        String vehicleName = promptNonEmpty(scanner, "Vehicle Name");
        int capacity = promptPositiveInt(scanner, "Vehicle Capacity");
        String fuelType = promptNonEmpty(scanner, "Fuel Type");
        String currentLocation = promptNonEmpty(scanner, "Current Location");
        String status = promptNonEmpty(scanner, "Initial Status (Idle/Available)");
        String driverName = promptNonEmpty(scanner, "Driver Name");
        String busNumber = promptNonEmpty(scanner, "Bus Number");
        String routeAssigned = promptNonEmpty(scanner, "Route Assigned");
        String specialAttribute = promptSpecialAttribute(scanner, busType);

        BusManager bus = BusFactory.createBus(busType, vehicleId, vehicleName, capacity, fuelType,
                currentLocation, status, driverName, busNumber, routeAssigned, specialAttribute);
        buses.add(bus);
        busIds.add(vehicleId);

        System.out.println("\n--- Passenger Details ---");
        String passengerId = promptUniqueId(scanner, "Passenger ID", passengerIds);
        String passengerName = promptNonEmpty(scanner, "Passenger Name");
        String phone = promptPhone(scanner);
        String email = promptEmail(scanner);
        Passenger passenger = new Passenger(passengerId, passengerName, phone, email);
        passengers.add(passenger);
        passengerIds.add(passengerId);

        System.out.println("\n--- Route Information ---");
        String routeId = promptUniqueId(scanner, "Route ID", routeIds);
        String startLocation = promptNonEmpty(scanner, "Start Location");
        String destination = promptNonEmpty(scanner, "Destination");
        double distance = promptPositiveDouble(scanner, "Distance (km)");
        String estimatedTime = promptNonEmpty(scanner, "Estimated Time");
        Route route = new Route(routeId, startLocation, destination, distance, estimatedTime);
        routes.add(route);
        routeIds.add(routeId);

        System.out.println("\nAssigning route to bus...");
        System.out.println(bus.assignRoute(route.getRouteId()));

        System.out.println("\nStarting bus...");
        System.out.println(bus.startVehicle());

        System.out.println("\n--- Booking Details ---");
        String bookingId = promptUniqueId(scanner, "Booking ID", bookingIds);
        String ticketId = promptUniqueId(scanner, "Ticket ID", ticketIds);
        int seatNumber = promptSeatNumber(scanner, bus);
        double baseFare = promptPositiveDouble(scanner, "Base Fare per km");

        Ticket ticket = new Ticket(ticketId, passenger, bus, seatNumber, 0.0);
        double price = ticket.calculateTicketPrice(baseFare, distance);
        ticket.setPrice(price);

        Booking booking = new Booking(bookingId, passenger, ticket, LocalDate.now(), "Pending");
        if (bus.bookSeat(passengerId, seatNumber)) {
            booking.confirmBooking();
            System.out.println("Booking confirmed: Seat " + seatNumber + " reserved for passenger " + passengerName + ".");
        } else {
            System.out.println("Booking failed: seat " + seatNumber + " is unavailable.");
            System.out.println("Exiting booking process.");
            scanner.close();
            return;
        }
        bookings.add(booking);
        bookingIds.add(bookingId);
        ticketIds.add(ticketId);

        System.out.println("\n--- Payment Processing ---");
        String paymentId = promptNonEmpty(scanner, "Payment ID");
        String paymentMethod = promptNonEmpty(scanner, "Payment Method");
        Payment payment = new Payment(paymentId, price, paymentMethod, "Pending");
        String paymentResult = payment.processPayment();
        payments.add(payment);
        System.out.println(paymentResult);

        bus.updateLocation(destination);
        bus.updateStatus("In Transit");

        System.out.println("\n=== Summary ===");
        System.out.println(bus.toString());
        System.out.println(passenger.toString());
        System.out.println(route.toString());
        System.out.println(ticket.toString());
        System.out.println(booking.toString());
        System.out.println(payment.toString());

        System.out.println("\n=== Reports ===");
        System.out.println(ReportGenerator.generateDailyBookingsReport(bookings));
        System.out.println(ReportGenerator.generateRevenueReport(payments));
        System.out.println(ReportGenerator.generateBusUsageReport(buses));
        System.out.println(ReportGenerator.generatePassengerStatistics(passengers));

        scanner.close();
    }

    private static String promptNonEmpty(Scanner scanner, String fieldName) {
        while (true) {
            System.out.print(fieldName + ": ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validateNonEmpty(input, fieldName);
            if (error == null) {
                return input;
            }
            System.out.println("Error: " + error);
        }
    }

    private static String promptUniqueId(Scanner scanner, String fieldName, Set<String> existingIds) {
        while (true) {
            System.out.print(fieldName + ": ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validateId(input, fieldName, existingIds);
            if (error == null) {
                return input;
            }
            System.out.println("Error: " + error);
        }
    }

    private static int promptPositiveInt(Scanner scanner, String fieldName) {
        while (true) {
            System.out.print(fieldName + ": ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validatePositiveInt(input, fieldName);
            if (error == null) {
                return Integer.parseInt(input);
            }
            System.out.println("Error: " + error);
        }
    }

    private static double promptPositiveDouble(Scanner scanner, String fieldName) {
        while (true) {
            System.out.print(fieldName + ": ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validatePositiveDouble(input, fieldName);
            if (error == null) {
                return Double.parseDouble(input);
            }
            System.out.println("Error: " + error);
        }
    }

    private static String promptBusType(Scanner scanner) {
        while (true) {
            System.out.print("Bus Type (City, Express, Luxury, School, Tourist, Electric): ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validateBusType(input);
            if (error == null) {
                return input;
            }
            System.out.println("Error: " + error);
        }
    }

    private static String promptPhone(Scanner scanner) {
        while (true) {
            System.out.print("Phone Number: ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validatePhoneNumber(input);
            if (error == null) {
                return input;
            }
            System.out.println("Error: " + error);
        }
    }

    private static String promptEmail(Scanner scanner) {
        while (true) {
            System.out.print("Email: ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validateEmail(input);
            if (error == null) {
                return input;
            }
            System.out.println("Error: " + error);
        }
    }

    private static int promptSeatNumber(Scanner scanner, BusManager bus) {
        while (true) {
            System.out.print("Seat Number: ");
            String input = scanner.nextLine().trim();
            String error = InputValidator.validatePositiveInt(input, "Seat Number");
            if (error == null) {
                int seatNumber = Integer.parseInt(input);
                if (seatNumber > bus.getCapacity()) {
                    System.out.println("Error: Seat number exceeds bus capacity.");
                    continue;
                }
                if (bus.getBookedSeats().contains(seatNumber)) {
                    System.out.println("Error: Seat is already booked. Choose a different seat.");
                    continue;
                }
                return seatNumber;
            }
            System.out.println("Error: " + error);
        }
    }

    private static String promptSpecialAttribute(Scanner scanner, String busType) {
        switch (busType.toLowerCase()) {
            case "city":
                return promptYesNo(scanner, "WiFi available (yes/no)");
            case "express":
                return String.valueOf(promptPositiveInt(scanner, "Max Speed (km/h)"));
            case "luxury":
                return promptYesNo(scanner, "Recliner seats available (yes/no)");
            case "school":
                return promptNonEmpty(scanner, "School Name");
            case "tourist":
                return promptNonEmpty(scanner, "Tour Guide Name");
            case "electric":
                return String.valueOf(promptPositiveDouble(scanner, "Battery Capacity (kWh)"));
            default:
                return "";
        }
    }

    private static String promptYesNo(Scanner scanner, String fieldName) {
        while (true) {
            System.out.print(fieldName + ": ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("yes") || input.equals("no")) {
                return input;
            }
            System.out.println("Error: Enter 'yes' or 'no'.");
        }
    }
}
