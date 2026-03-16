package main;

/**
 * Driver class stores information about a rally driver.
 */
public class Driver {

    private String name;
    private String country;
    private int points;        // total championship points
    private RallyCar car;      // current car used by the driver

    private static int driverCount = 0;   // tracks total drivers created

    // Constructor
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.points = 0;
        driverCount++;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTotalPoints() {
        return points;
    }

    public RallyCar getCar() {
        return car;
    }

    // Allows switching cars between races
    public void setCar(RallyCar car) {
        this.car = car;
    }

    // Adds points to the driver's championship total
    public void addPoints(int pts) {
        points += pts;
    }

    // Static method to get total drivers
    public static int getTotalDrivers() {
        return driverCount;
    }
}
