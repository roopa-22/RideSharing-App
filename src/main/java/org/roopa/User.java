package org.roopa;

abstract class User {

    protected String name;
    protected Location location;
    protected String email;

    public User(String name, Location location, String email) {
        this.name = name;
        this.location = location;
        this.email = email;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

}
