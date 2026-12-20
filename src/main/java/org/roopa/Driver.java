package org.roopa;

public class Driver extends User {

    private Vehicle vehicle;

    public Driver(String name, Location location, String email, Vehicle vehicle) {
        super(name, location, email);
        this.vehicle = vehicle;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void notify(String message) {
        System.out.println("Notification for driver " + name + ": " + message);
    }
}
