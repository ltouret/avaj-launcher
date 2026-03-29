// import java.io.IOException;

public class WeatherTower extends Tower {
    // +string getWeather(Coordinates _coordinates)
    // +void changeWeather)

    public String getWeather(Coordinates p_coordinates) {
        WeatherProvider weatherProvider = WeatherProvider.getProvider();
        return weatherProvider.getCurrentWeather(p_coordinates);
    }

    public void changeWeather() {
        // Logic to change the weather conditions
        this.conditionsChanged();
    }
}