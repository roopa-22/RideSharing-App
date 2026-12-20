package org.roopa;

public interface FareStrategy {
    double calculateFare(Vehicle vehicle,double distanceInKm);
}

class StandardFareStrategy implements FareStrategy {

    @Override
    public double calculateFare(Vehicle vehicle, double distanceInKm) {
        return vehicle.getFarePerKm() * distanceInKm;
    }
}

class SharedFareStrategy implements FareStrategy {

    @Override
    public double calculateFare(Vehicle vehicle, double distanceInKm) {
        return vehicle.getFarePerKm() * distanceInKm * 0.5;
    }
}

class LuxuryFareStrategy implements FareStrategy {

    @Override
    public double calculateFare(Vehicle vehicle, double distanceInKm) {
        return vehicle.getFarePerKm() * distanceInKm * 1.5;
    }
}

