package org.roopa;

public class Bike extends Vehicle{

    public Bike(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public double getFarePerKm() {
        return 10.0;
    }

}
