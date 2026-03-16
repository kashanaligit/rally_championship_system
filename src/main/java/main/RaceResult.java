package main;

import java.util.Map;

/**
 * Interface defining how race results should behave.
 */
public interface RaceResult {

    // Record a driver's finishing position
    void recordResult(Driver driver, int position);

    // Get results of the race
    Map<Driver, Integer> getResults();

    // Name of the rally
    String getRaceName();
}
