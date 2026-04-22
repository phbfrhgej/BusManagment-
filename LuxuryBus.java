public class LuxuryBus extends BusManager {
    private boolean hasRecliners;

    public LuxuryBus() {
        super();
        this.hasRecliners = true;
    }

    public LuxuryBus(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                     String driverName, String busNumber, String routeAssigned, boolean hasRecliners) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.hasRecliners = hasRecliners;
    }

    public boolean isHasRecliners() {
        return hasRecliners;
    }

    public void setHasRecliners(boolean hasRecliners) {
        this.hasRecliners = hasRecliners;
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double base = super.calculateFuelConsumption(distance);
        return base * 1.2;
    }

    @Override
    public String assignRoute(String route) {
        setRouteAssigned(route);
        return "Luxury route " + route + " assigned to luxury bus " + getBusNumber() + ".";
    }

    @Override
    public String generateVehicleReport() {
        return "LuxuryBusReport[Bus=" + getBusNumber() + ", Recliners=" + hasRecliners + ", FreeSeats=" + getAvailableSeats() + "]";
    }

    @Override
    public String toString() {
        return "LuxuryBus{" +
                "busNumber='" + getBusNumber() + '\'' +
                ", recliners=" + hasRecliners +
                ", driverName='" + getDriverName() + '\'' +
                ", routeAssigned='" + getRouteAssigned() + '\'' +
                '}';
    }
}
