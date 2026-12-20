package org.roopa;

enum RideStatus {
    SCHEDULED,
    ONGOING,
    COMPLETED
}
public class Ride {
    private Passenger passenger;
    private Driver driver;
    private double distance;
    private double fare;
    private RideStatus status;
    private FareStrategy fareStrategy;

    public Ride(Passenger passenger, Driver driver, double distance, FareStrategy fareStrategy) {
        this.passenger = passenger;
        this.driver = driver;
        this.distance = distance;
        this.fareStrategy = fareStrategy;
        this.status = RideStatus.SCHEDULED;
    }

    public void calculateFare() {
        this.fare = fareStrategy.calculateFare(driver.getVehicle(), distance);
    }

    public void updateStatus(RideStatus status) {
        this.status = status;
        notifyUsers(status);
    }

    public void notifyUsers(RideStatus status) {
        passenger.notify("Your ride status has been updated to: " + status);
        driver.notify("Your ride status has been updated to: " + status);
    }

    public double getFare() {
        return fare;
    }
}

