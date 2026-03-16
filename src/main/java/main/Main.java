package main;

public class Main {

    public static void main(String[] args) {

        // Get singleton manager
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // Create cars
        RallyCar gravelCar = new GravelCar("Toyota", "GR Yaris", 300);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 315);

        // Create drivers (with correct accent characters)
        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        // Register drivers
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // First race
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyväskylä)");

        race1.recordResult(ogier,1);
        race1.recordResult(tanak,2);
        race1.recordResult(rovanpera,3);
        race1.recordResult(neuville,4);

        manager.addRaceResult(race1);

        // Second race
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");

        race2.recordResult(rovanpera,1);
        race2.recordResult(neuville,2);
        race2.recordResult(ogier,3);
        race2.recordResult(tanak,4);

        manager.addRaceResult(race2);

        // Print standings
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");

        int pos = 1;
        for (Driver d : manager.getStandings()) {

            System.out.println(pos++ + ". " + d.getName()
                    + " (" + d.getCountry() + "): "
                    + d.getTotalPoints() + " points");
        }

        // Leader
        Driver leader = ChampionshipManager.getLeadingDriver();

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        System.out.println(leader.getName()
                + " with "
                + leader.getTotalPoints()
                + " points");

        // Statistics
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.totalRacesHeld());

        // Format average with comma instead of dot
        String avg = String.format("%.2f",
                ChampionshipStatistics.averagePointsPerDriver()).replace('.', ',');

        System.out.println("Average Points Per Driver: " + avg);

        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.mostSuccessfulCountry());

        System.out.println("Total Championship Points: "
                + ChampionshipManager.getTotalChampionshipPoints());

        // Race results
        System.out.println("\n===== RACE RESULTS =====");

        for (RaceResult r : manager.getRaceResults()) {

            System.out.println("Race: " + r.getRaceName());

            int p = 1;

            for (var entry : r.getResults().entrySet()) {

                System.out.println(" Position " + p++
                        + ": " + entry.getKey().getName()
                        + " - " + entry.getValue()
                        + " points");
            }
        }

        // Car performance comparison
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: "
                + gravelCar.calculatePerformance());

        System.out.println("Asphalt Car Performance: "
                + asphaltCar.calculatePerformance());
    }
}   