package fr.fortytwo.avaj.aircraft;

import fr.fortytwo.avaj.weather.WeatherTower;

public abstract class Flyable {
  protected WeatherTower weatherTower;

  public abstract String identify();

  public abstract void updateConditions();

  public void registerTower(WeatherTower p_tower) {
    if (p_tower == null) {
      return;
    }
    this.weatherTower = p_tower;
    this.weatherTower.register(this);
  }
}