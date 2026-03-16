package main;

/**
 * Abstract base class for all rally cars.
 * Other car types will extend this class.
 */
public abstract class RallyCar {

    protected String make;
    protected String model;
    protected int horsepower;

    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    // Each car type calculates performance differently
    public abstract double calculatePerformance();
}
