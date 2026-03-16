package main;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Concrete implementation of RaceResult.
 * Stores positions and points for a rally race.
 */
public class RallyRaceResult implements RaceResult {

    private String raceName;
    private Map<Driver, Integer> raceResults = new LinkedHashMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public void recordResult(Driver driver, int position) {

        int pointsAwarded;

        // Standard rally championship points
        switch (position) {
            case 1: pointsAwarded = 25; break;
            case 2: pointsAwarded = 18; break;
            case 3: pointsAwarded = 15; break;
            case 4: pointsAwarded = 12; break;
            default: pointsAwarded = 0;
        }

        driver.addPoints(pointsAwarded);
        raceResults.put(driver, pointsAwarded);
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return raceResults;
    }

    @Override
    public String getRaceName() {
        return raceName;
    }
}
