import java.util.HashSet;
import java.util.Set;

public class BusManager extends Vehicle implements Bookable, Trackable {
    private String driverName;
    private String busNumber;
    private String routeAssigned;
    private Set<Integer> bookedSeats;

    public BusManager() {
        super();
        this.driverName = "";
        this.busNumber = "";
        this.routeAssigned = "";
        this.bookedSeats = new HashSet<>();
    }

    public BusManager(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
        this.bookedSeats = new HashSet<>();
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public String getRouteAssigned() {
        return routeAssigned;
    }

    public void setRouteAssigned(String routeAssigned) {
        this.routeAssigned = routeAssigned;
    }

    public Set<Integer> getBookedSeats() {
        return bookedSeats;
    }

    public int getAvailableSeats() {
        return getCapacity() - bookedSeats.size();
    }

    @Override
    public String toString() {
        return "BusManager{" +
                "vehicleId='" + getVehicleId() + '\'' +
                ", vehicleName='" + getVehicleName() + '\'' +
                ", capacity=" + getCapacity() +
                ", fuelType='" + getFuelType() + '\'' +
                ", currentLocation='" + getCurrentLocation() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", driverName='" + driverName + '\'' +
                ", busNumber='" + busNumber + '\'' +
                ", routeAssigned='" + routeAssigned + '\'' +
                ", bookedSeats=" + bookedSeats.size() +
                '}';
    }

    @Override
    public String startVehicle() {
        setStatus("Running");
        return "Bus " + getBusNumber() + " started.";
    }

    @Override
    public String stopVehicle() {
        setStatus("Stopped");
        return "Bus " + getBusNumber() + " stopped.";
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double consumptionRate = 0.2; // basic estimate per km
        return distance * consumptionRate;
    }

    @Override
    public boolean checkAvailability() {
        return bookedSeats.size() < getCapacity();
    }

    @Override
    public String assignRoute(String route) {
        setRouteAssigned(route);
        return "Route " + route + " assigned to bus " + getBusNumber() + ".";
    }

    @Override
    public String updateLocation(String location) {
        setCurrentLocation(location);
        return "Location updated to " + location + " for bus " + getBusNumber() + ".";
    }

    @Override
    public String trackLocation() {
        return "Current location of bus " + getBusNumber() + " is " + getCurrentLocation() + ".";
    }

    @Override
    public void updateStatus(String newStatus) {
        setStatus(newStatus);
    }

    @Override
    public String performMaintenanceCheck() {
        setStatus("Under Maintenance");
        return "Maintenance check completed for bus " + getBusNumber() + ".";
    }

    @Override
    public String generateVehicleReport() {
        return "BusReport[Bus=" + getBusNumber() + ", Route=" + routeAssigned + ", Status=" + getStatus() + ", AvailableSeats=" + getAvailableSeats() + "]";
    }

    @Override
    public boolean bookSeat(String passengerId, int seatNumber) {
        if (seatNumber <= 0 || seatNumber > getCapacity()) {
            return false;
        }
        if (!checkAvailability()) {
            return false;
        }
        return bookedSeats.add(seatNumber);
    }

    public boolean cancelSeat(int seatNumber) {
        return bookedSeats.remove(seatNumber);
    }

    @Override
    public boolean cancelBooking(String ticketId) {
        // Cancellation logic based on ticket is handled by the booking system.
        return true;
    }

    @Override
    public double calculateFare(double baseFare, double distance) {
        return baseFare * distance;
    }
}
