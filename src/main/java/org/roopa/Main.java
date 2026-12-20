package org.roopa;

public class Main {
    public static void main(String[] args) {
        Location loc1 = new Location(12.9716, 77.5946);  // Bangalore
        Location loc2 = new Location(12.9352, 77.6245);  // Near Bangalore
        Location loc3 = new Location(13.0352, 77.6175);  // Another place near Bangalore


        Vehicle vehicle1 = new Car( "KA53AB1234");
        Vehicle vehicle2 = new Bike("AP34CD5678");

        Driver driver1 = new Driver("John", loc2, "john@gmail.com", vehicle1);
        Driver driver2 = new Driver("Alice", loc3, "alice@gmail.com", vehicle2);

        Passenger passenger1 = new Passenger("Shiv", loc1,"shiv@gmail.com");
        Passenger passenger2 = new Passenger("Ravi", loc2,"ravi@gmail.com");

        RideMatchingSystem ridematchingService = new RideMatchingSystem();

        ridematchingService.addDriver(driver1);
        ridematchingService.addDriver(driver2);

        ridematchingService.requestRide(passenger2, 10, new SharedFareStrategy());
    }
}