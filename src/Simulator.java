// import java.io.IOException;

public class Simulator {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java fr.fortytwo.avaj.Simulator <scenario.txt>");
            return;
        }

        try {
            // ! ADD global try catch for IOException and my custom exceptions
            Parser parser = new Parser();
            parser.parseFile(args[0]);
            // ! if the file is parsed successfully, we can start the simulation
            // ! move this to its own simulation class that will take care of the simulation
            // and the weather tower
            // ! we register each aircraft to the weather tower and start the simulation
            WeatherTower weatherTower = new WeatherTower();
            for (Flyable flyable : parser.getAircrafts()) {
                flyable.registerTower(weatherTower); // <- add the logs for the registration in the registerTower method
                                                     // of each aircraft class
            }
            // ? dummy loop to simulate the weather changes, we will replace this with a
            // proper simulation loop later
            // ? logger to test
            for (int i = 0; i < parser.getSimulations(); i++) {
                Logger.getLogger().log("Simulation step: " + (i + 1));
                weatherTower.changeWeather();
            }
            Logger.getLogger().writeToFile();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            // e.printStackTrace();
        }
    }
}