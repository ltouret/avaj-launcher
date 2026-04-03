package fr.fortytwo.avaj.weather;

import fr.fortytwo.avaj.aircraft.Coordinates;

import java.util.Random;

public class WeatherProvider {
    private String[] weather = { "RAIN", "FOG", "SUN", "SNOW" };
    private static WeatherProvider weatherProvider = null;

    private WeatherProvider() {
    }

    public static WeatherProvider getProvider() {
        if (weatherProvider == null) {
            weatherProvider = new WeatherProvider();
        }
        return weatherProvider;
    }

    public String getCurrentWeather(Coordinates p_coordinates) {
		int coord = p_coordinates.getLongitude() + p_coordinates.getLatitude() + p_coordinates.getHeight();
		int seed = coord + new Random().nextInt(100);
		return (weather[seed % 4]);
    }
}