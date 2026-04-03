package fr.fortytwo.avaj;

import fr.fortytwo.avaj.aircraft.Flyable;
import fr.fortytwo.avaj.util.Logger;
import fr.fortytwo.avaj.util.Parser;
import fr.fortytwo.avaj.weather.WeatherTower;

public class Simulator {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java fr.fortytwo.avaj.Simulator <scenario.txt>");
            return;
        }

        try {
            Parser parser = new Parser();
            parser.parseFile(args[0]);
            WeatherTower weatherTower = new WeatherTower();
            for (Flyable flyable : parser.getAircrafts()) {
                flyable.registerTower(weatherTower);
            }
            for (int i = 0; i < parser.getSimulations(); i++) {
                weatherTower.changeWeather();
            }
            Logger.getLogger().writeToFile();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}