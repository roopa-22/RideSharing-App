package org.roopa;

public class Passenger extends User {

    public Passenger(String name, Location location, String email) {
        super(name, location, email);
    }

    public void notify(String message) {
        System.out.println("Notification for passenger " + name + ": " + message);
    }

}

