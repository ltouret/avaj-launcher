package fr.fortytwo.avaj.weather;

import fr.fortytwo.avaj.aircraft.Coordinates;

public class WeatherTower extends Tower {
    public String getWeather(Coordinates p_coordinates) {
        WeatherProvider weatherProvider = WeatherProvider.getProvider();
        return weatherProvider.getCurrentWeather(p_coordinates);
    }

    public void changeWeather() {
        this.conditionsChanged();
    }
}