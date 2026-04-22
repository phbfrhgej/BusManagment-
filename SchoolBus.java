public class SchoolBus extends BusManager {
    private String schoolName;

    public SchoolBus() {
        super();
        this.schoolName = "Unknown School";
    }

    public SchoolBus(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                     String driverName, String busNumber, String routeAssigned, String schoolName) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.schoolName = schoolName;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    @Override
    public boolean checkAvailability() {
        return getAvailableSeats() > 0;
    }

    @Override
    public String updateLocation(String location) {
        setCurrentLocation(location);
        return "School bus for " + schoolName + " moved to " + location + ".";
    }

    @Override
    public String generateVehicleReport() {
        return "SchoolBusReport[School=" + schoolName + ", Bus=" + getBusNumber() + ", SeatsLeft=" + getAvailableSeats() + "]";
    }

    @Override
    public String toString() {
        return "SchoolBus{" +
                "busNumber='" + getBusNumber() + '\'' +
                ", schoolName='" + schoolName + '\'' +
                ", routeAssigned='" + getRouteAssigned() + '\'' +
                '}';
    }
}
