import java.time.LocalDateTime;

public class Schedule {
    private String scheduleId;
    private BusManager bus;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Route route;

    public Schedule() {
        this.scheduleId = "";
        this.bus = null;
        this.departureTime = LocalDateTime.now();
        this.arrivalTime = LocalDateTime.now();
        this.route = null;
    }

    public Schedule(String scheduleId, BusManager bus, LocalDateTime departureTime, LocalDateTime arrivalTime, Route route) {
        this.scheduleId = scheduleId;
        this.bus = bus;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.route = route;
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public BusManager getBus() {
        return bus;
    }

    public void setBus(BusManager bus) {
        this.bus = bus;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    @Override
    public String toString() {
        return "Schedule{" +
                "ID='" + scheduleId + '\'' +
                ", Bus='" + (bus != null ? bus.getBusNumber() : "None") + '\'' +
                ", Departure='" + departureTime + '\'' +
                ", Arrival='" + arrivalTime + '\'' +
                ", Route='" + (route != null ? route.getRouteId() : "None") + '\'' +
                '}';
    }
}
