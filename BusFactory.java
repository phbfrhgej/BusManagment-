public class BusFactory {
    public static BusManager createBus(String busType, String vehicleId, String vehicleName, int capacity,
                                       String fuelType, String currentLocation, String status,
                                       String driverName, String busNumber, String routeAssigned,
                                       String specialAttribute) {
        switch (busType.toLowerCase()) {
            case "city":
                boolean wifi = "yes".equalsIgnoreCase(specialAttribute) || "true".equalsIgnoreCase(specialAttribute);
                return new CityBus(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned, wifi);
            case "express":
                int maxSpeed = 120;
                try {
                    maxSpeed = Integer.parseInt(specialAttribute);
                } catch (NumberFormatException ignored) {
                }
                return new ExpressBus(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned, maxSpeed);
            case "luxury":
                boolean recliners = "yes".equalsIgnoreCase(specialAttribute) || "true".equalsIgnoreCase(specialAttribute);
                return new LuxuryBus(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned, recliners);
            case "school":
                return new SchoolBus(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned, specialAttribute);
            case "tourist":
                return new TouristBus(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned, specialAttribute);
            case "electric":
                double batteryCapacity = 200.0;
                try {
                    batteryCapacity = Double.parseDouble(specialAttribute);
                } catch (NumberFormatException ignored) {
                }
                return new ElectricBus(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned, batteryCapacity);
            default:
                return new BusManager(vehicleId, vehicleName, capacity, fuelType, currentLocation, status,
                        driverName, busNumber, routeAssigned);
        }
    }
}
