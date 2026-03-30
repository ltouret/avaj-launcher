// import java.io.IOException;

public class Baloon extends Aircraft {
  public Baloon(Long p_id, String p_name, Coordinates p_coordinate) {
    super(p_id, p_name, p_coordinate);
  }

  //TODO call logger and log the changes in the coordinates for each weather condition
  public void updateConditions() {
    String weather = this.weatherTower.getWeather(this.coordinates);

    switch (weather) {
      case "SUN":
        this.coordinates.adjustLongitude(2);
        this.coordinates.adjustHeight(4);
        break;
      case "RAIN":
        this.coordinates.adjustHeight(-5);
        break;
      case "FOG":
        this.coordinates.adjustHeight(-3);
        break;
      case "SNOW":
        this.coordinates.adjustHeight(-15);
        break;
    }
    if (this.coordinates.getHeight() <= 0) {
      this.weatherTower.unregister(this);
    }
  }
}