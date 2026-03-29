// import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java fr.fortytwo.avaj.Main <scenario.txt>");
            return;
        }

        //! ADD global try catch for IOException and my custom exceptions
        Parser parser = new Parser();
        parser.parseFile(args[0]);
        // ! if the file is parsed successfully, we can start the simulation
        // ! move this to its own simulation class that will take care of the simulation and the weather tower
        // ! we register each aircraft to the weather tower and start the simulation
        {
         WeatherTower weatherTower = new WeatherTower();
         for (Flyable flyable : parser.getAircrafts()) {
             flyable.registerTower(weatherTower);
         }
         //? dummy loop to simulate the weather changes, we will replace this with a proper simulation loop later
         for (int i = 0; i < parser.getSimulations(); i++) {
             weatherTower.changeWeather();
         }
        }
    }
}