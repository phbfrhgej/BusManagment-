public class CityBus extends BusManager {
    private boolean wifiAvailable;

    public CityBus() {
        super();
        this.wifiAvailable = false;
    }

    public CityBus(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                   String driverName, String busNumber, String routeAssigned, boolean wifiAvailable) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.wifiAvailable = wifiAvailable;
    }

    public boolean isWifiAvailable() {
        return wifiAvailable;
    }

    public void setWifiAvailable(boolean wifiAvailable) {
        this.wifiAvailable = wifiAvailable;
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double base = super.calculateFuelConsumption(distance);
        return base * 1.05; // city traffic overhead
    }

    @Override
    public String assignRoute(String route) {
        String result = super.assignRoute(route);
        return result + " (City route)";
    }

    @Override
    public String generateVehicleReport() {
        return "CityBusReport[Bus=" + getBusNumber() + ", Wifi=" + wifiAvailable + ", AvailableSeats=" + getAvailableSeats() + "]";
    }

    @Override
    public String toString() {
        return "CityBus{" +
                "busNumber='" + getBusNumber() + '\'' +
                ", driverName='" + getDriverName() + '\'' +
                ", routeAssigned='" + getRouteAssigned() + '\'' +
                ", capacity=" + getCapacity() +
                ", wifiAvailable=" + wifiAvailable +
                '}';
    }
}
