package main;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class containing only static statistics methods.
 */
public class ChampionshipStatistics {

    // Average championship points per driver
    public static double averagePointsPerDriver() {

        ChampionshipManager cm = ChampionshipManager.getInstance();

        if (cm.getDrivers().isEmpty()) {
            return 0;
        }

        return (double) ChampionshipManager.getTotalChampionshipPoints()
                / cm.getDrivers().size();
    }

    // Finds which country has the most total points
    public static String mostSuccessfulCountry() {

        ChampionshipManager cm = ChampionshipManager.getInstance();
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : cm.getDrivers()) {

            countryPoints.put(
                    d.getCountry(),
                    countryPoints.getOrDefault(d.getCountry(), 0)
                            + d.getTotalPoints()
            );
        }

        return countryPoints.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    // Total races held in the championship
    public static int totalRacesHeld() {
        return ChampionshipManager.getInstance().getTotalRaces();
    }
}