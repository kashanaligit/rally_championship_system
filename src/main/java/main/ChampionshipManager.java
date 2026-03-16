package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton class responsible for managing the championship.
 */
public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> driverList = new ArrayList<>();
    private List<RaceResult> raceList = new ArrayList<>();

    // private constructor prevents direct creation
    private ChampionshipManager() {}

    // Returns the single instance
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    // Register a new driver
    public void registerDriver(Driver d) {
        driverList.add(d);
    }

    // Store a race result
    public void addRaceResult(RaceResult result) {
        raceList.add(result);
    }

    // Returns drivers sorted by points
    public List<Driver> getStandings() {

        driverList.sort(
                Comparator.comparingInt(Driver::getTotalPoints).reversed()
        );

        return driverList;
    }

    // Static method to find the championship leader
    public static Driver getLeadingDriver() {

        ChampionshipManager cm = getInstance();

        return cm.driverList.stream()
                .max(Comparator.comparingInt(Driver::getTotalPoints))
                .orElse(null);
    }

    // Static method calculating total points
    public static int getTotalChampionshipPoints() {

        ChampionshipManager cm = getInstance();

        return cm.driverList.stream()
                .mapToInt(Driver::getTotalPoints)
                .sum();
    }

    public List<RaceResult> getRaceResults() {
        return raceList;
    }

    public int getTotalRaces() {
        return raceList.size();
    }

    public List<Driver> getDrivers() {
        return driverList;
    }
}
