package org.roopa;

public class Location {

    private double latitude;
    private double longtitude;

    public Location(double latitude, double longtitude) {
        this.latitude = latitude;
        this.longtitude = longtitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongtitude() {
        return longtitude;
    }

    public double calcDistance(Location loc2) {
        double dx = this.latitude - loc2.getLatitude();
        double dy = this.longtitude - loc2.getLongtitude();

        return Math.sqrt(dx * dx + dy * dy);
    }

}
