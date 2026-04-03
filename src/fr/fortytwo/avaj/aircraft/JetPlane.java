package fr.fortytwo.avaj.aircraft;

import fr.fortytwo.avaj.util.Logger;

public class JetPlane extends Aircraft {
  public JetPlane(Long p_id, String p_name, Coordinates p_coordinate) {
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
        logger.log(identify() + ": It's a beautiful day to break the sound barrier.");
        break;
      case "RAIN":
        this.coordinates.adjustLongitude(5);
        logger.log(identify() + ": It's raining. Better watch out for lightings.");
        break;
      case "FOG":
        this.coordinates.adjustLongitude(1);
        logger.log(identify() + ": Visibility is trash... flying on vibes and instruments.");
        break;
      case "SNOW":
        this.coordinates.adjustHeight(-12);
        logger.log(identify() + ": OMG! Winter is coming!");
        break;
    }
    if (this.coordinates.getHeight() <= 0) {
      logger.log(identify() + " landing.");
      this.weatherTower.unregister(this);
    }
  }
}