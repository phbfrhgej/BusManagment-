public class ExpressBus extends BusManager {
    private int maxSpeed;

    public ExpressBus() {
        super();
        this.maxSpeed = 100;
    }

    public ExpressBus(String vehicleId, String vehicleName, int capacity, String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned, int maxSpeed) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.maxSpeed = maxSpeed;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String startVehicle() {
        setStatus("Express Running");
        return "Express bus " + getBusNumber() + " is now running at a maximum speed of " + maxSpeed + " km/h.";
    }

    @Override
    public double calculateFuelConsumption(double distance) {
        double base = super.calculateFuelConsumption(distance);
        return base * 1.1;
    }

    @Override
    public String generateVehicleReport() {
        return "ExpressBusReport[Bus=" + getBusNumber() + ", MaxSpeed=" + maxSpeed + ", SeatsLeft=" + getAvailableSeats() + "]";
    }

    @Override
    public String toString() {
        return "ExpressBus{" +
                "busNumber='" + getBusNumber() + '\'' +
                ", maxSpeed=" + maxSpeed +
                ", driverName='" + getDriverName() + '\'' +
                ", routeAssigned='" + getRouteAssigned() + '\'' +
                '}';
    }
}
