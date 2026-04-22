public class TouristBus extends BusManager {
    private String tourGuideName;

    public TouristBus() {
        super();
        this.tourGuideName = "Unknown Guide";
    }

    public TouristBus(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned, String tourGuideName) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.tourGuideName = tourGuideName;
    }

    public String getTourGuideName() {
        return tourGuideName;
    }

    public void setTourGuideName(String tourGuideName) {
        this.tourGuideName = tourGuideName;
    }

    @Override
    public String startVehicle() {
        setStatus("Tour started");
        return "Tourist bus " + getBusNumber() + " started with guide " + tourGuideName + ".";
    }

    @Override
    public String performMaintenanceCheck() {
        setStatus("Tour Maintenance Scheduled");
        return "Tour guide " + tourGuideName + " will inspect tourist bus " + getBusNumber() + ".";
    }

    @Override
    public String generateVehicleReport() {
        return "TouristBusReport[Bus=" + getBusNumber() + ", Guide=" + tourGuideName + ", SeatsLeft=" + getAvailableSeats() + "]";
    }

    @Override
    public String toString() {
        return "TouristBus{" +
                "busNumber='" + getBusNumber() + '\'' +
                ", tourGuideName='" + tourGuideName + '\'' +
                ", routeAssigned='" + getRouteAssigned() + '\'' +
                '}';
    }
}
