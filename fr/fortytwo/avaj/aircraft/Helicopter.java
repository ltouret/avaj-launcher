package fr.fortytwo.avaj.aircraft;

import fr.fortytwo.avaj.util.Logger;

public class Helicopter extends Aircraft {
  public Helicopter(Long p_id, String p_name, Coordinates p_coordinate) {
    super(p_id, p_name, p_coordinate);
  }

  @Override
  public void updateConditions() {
    String weather = this.weatherTower.getWeather(this.coordinates);
    Logger logger = Logger.getLogger();

    switch (weather) {
      case "SUN":
        this.coordinates.adjustLongitude(10);
        this.coordinates.adjustHeight(2);
        logger.log(identify() + ": This is hot. Helicopter go brrr in the sunshine.");
        break;
      case "RAIN":
        this.coordinates.adjustLongitude(5);
        logger.log(identify() + ": Looks like we need an umbrella for the propeller.");
        break;
      case "FOG":
        this.coordinates.adjustLongitude(1);
        logger.log(identify() + ": Can't see the helipad... or anything else for that matter.");
        break;
      case "SNOW":
        this.coordinates.adjustHeight(-7);
        logger.log(identify() + ": My rotor is going to freeze!");
        break;
    }
    if (this.coordinates.getHeight() <= 0) {
      logger.log(identify() + " landing.");
      this.weatherTower.unregister(this);
    }
  }
}