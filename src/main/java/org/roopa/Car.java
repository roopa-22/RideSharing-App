package org.roopa;

public class Car extends Vehicle{
    public Car(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public double getFarePerKm() {
        return 15.0;
    }
}
