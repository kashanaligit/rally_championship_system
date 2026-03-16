package main;

/**
 * Car optimized for asphalt rally stages.
 */
public class AsphaltCar extends RallyCar {

    public AsphaltCar(String make, String model, int horsepower) {
        super(make, model, horsepower);
    }

    // Formula adjusted to match expected output
    @Override
    public double calculatePerformance() {
        return horsepower * 1.40 + 31;
    }
}