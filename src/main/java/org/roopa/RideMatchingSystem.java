package org.roopa;

import java.util.ArrayList;
import java.util.List;

public class RideMatchingSystem {
    private List<Driver> drivers = new ArrayList<>();

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public void requestRide(Passenger passenger, double distance, FareStrategy fareStrategy) {

        if(drivers.isEmpty()) {
            passenger.notify("No drivers available at the moment.");
            return;
        }

        Driver assignedDriver = findNearestDriver(passenger.getLocation());

        drivers.remove(assignedDriver);

        Ride ride = new Ride(passenger, assignedDriver, distance, fareStrategy);

        ride.calculateFare();

        passenger.notify("Ride booked with Fare: " + ride.getFare());
        assignedDriver.notify("Ride booked with Fare: " + ride.getFare());

        ride.updateStatus(RideStatus.ONGOING);

        ride.updateStatus(RideStatus.COMPLETED);

        drivers.add(assignedDriver);

        return;
    }

    public Driver findNearestDriver(Location passengerLocation) {
        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for(Driver driver : drivers) {
            double distance = driver.getLocation().calcDistance(passengerLocation);
            if(distance < minDistance) {
                minDistance = distance;
                nearestDriver = driver;
            }
        }
        return nearestDriver;
    }

}

