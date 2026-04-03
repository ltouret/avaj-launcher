package fr.fortytwo.avaj.aircraft;

import fr.fortytwo.avaj.util.Logger;

public class Balloon extends Aircraft {
  public Balloon(Long p_id, String p_name, Coordinates p_coordinate) {
    super(p_id, p_name, p_coordinate);
  }

  @Override
  public void updateConditions() {
    String weather = this.weatherTower.getWeather(this.coordinates);
    Logger logger = Logger.getLogger();

    switch (weather) {
      case "SUN":
        this.coordinates.adjustLongitude(2);
        this.coordinates.adjustHeight(4);
        logger.log(identify() + ": Let's enjoy the good weather and take some pics.");
        break;
      case "RAIN":
        this.coordinates.adjustHeight(-5);
        logger.log(identify() + ": Damn you rain! You messed up my balloon.");
        break;
      case "FOG":
        this.coordinates.adjustHeight(-3);
        logger.log(identify() + ": I can't see a thing through this fog... Is that a building?!");
        break;
      case "SNOW":
        this.coordinates.adjustHeight(-15);
        logger.log(identify() + ": It's snowing. We're gonna crash.");
        break;
    }
    if (this.coordinates.getHeight() <= 0) {
      logger.log(identify() + " landing.");
      this.weatherTower.unregister(this);
    }
  }
}