package fr.fortytwo.avaj.weather;

import fr.fortytwo.avaj.aircraft.Coordinates;

public class WeatherTower extends Tower {
    // +string getWeather(Coordinates _coordinates)
    // +void changeWeather)

    public String getWeather(Coordinates p_coordinates) {
        WeatherProvider weatherProvider = WeatherProvider.getProvider();
        return weatherProvider.getCurrentWeather(p_coordinates);
    }

    public void changeWeather() {
        this.conditionsChanged();
    }
}