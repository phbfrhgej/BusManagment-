public class ElectricBus extends BusManager {
    private double batteryCapacity;

    public ElectricBus() {
        super();
        this.batteryCapacity = 200.0;
    }

    public ElectricBus(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                       String driverName, String busNumber, String routeAssigned, double batteryCapacity) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.batteryCapacity = batteryCapacity;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        return (distance / 100.0) * 20.0;
    }

    @Override
    public String performMaintenanceCheck() {
        setStatus("Battery Check in Progress");
        return "Electric bus " + getBusNumber() + " battery check scheduled.";
    }

    @Override
    public String generateVehicleReport() {
        return "ElectricBusReport[Bus=" + getBusNumber() + ", Battery=" + batteryCapacity + "kWh, SeatsLeft=" + getAvailableSeats() + "]";
    }

    @Override
    public String toString() {
        return "ElectricBus{" +
                "busNumber='" + getBusNumber() + '\'' +
                ", batteryCapacity=" + batteryCapacity +
                ", driverName='" + getDriverName() + '\'' +
                ", routeAssigned='" + getRouteAssigned() + '\'' +
                '}';
    }
}
