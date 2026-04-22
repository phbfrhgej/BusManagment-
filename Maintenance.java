import java.time.LocalDate;

public class Maintenance {
    private String maintenanceId;
    private Vehicle vehicle;
    private LocalDate maintenanceDate;
    private String description;

    public Maintenance() {
        this.maintenanceId = "";
        this.vehicle = null;
        this.maintenanceDate = LocalDate.now();
        this.description = "";
    }

    public Maintenance(String maintenanceId, Vehicle vehicle, LocalDate maintenanceDate, String description) {
        this.maintenanceId = maintenanceId;
        this.vehicle = vehicle;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
    }

    public String getMaintenanceId() {
        return maintenanceId;
    }

    public void setMaintenanceId(String maintenanceId) {
        this.maintenanceId = maintenanceId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }

    public void setMaintenanceDate(LocalDate maintenanceDate) {
        this.maintenanceDate = maintenanceDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String scheduleMaintenance() {
        if (vehicle == null) {
            return "No vehicle selected for maintenance.";
        }
        return "Maintenance scheduled on " + maintenanceDate + " for vehicle " + vehicle.getVehicleId() + ".";
    }

    @Override
    public String toString() {
        return "Maintenance{" +
                "ID='" + maintenanceId + '\'' +
                ", Vehicle='" + (vehicle != null ? vehicle.getVehicleId() : "None") + '\'' +
                ", Date='" + maintenanceDate + '\'' +
                ", Description='" + description + '\'' +
                '}';
    }
}
