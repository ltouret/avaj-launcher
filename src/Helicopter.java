// import java.io.IOException;

public class Helicopter extends Aircraft {
  public Helicopter(Long p_id, String p_name, Coordinates p_coordinate) {
    super(p_id, p_name, p_coordinate);
  }

  //TODO call logger and log the changes in the coordinates for each weather condition
  public void updateConditions() {
    String weather = this.weatherTower.getWeather(this.coordinates);

    switch (weather) {
      case "SUN":
        this.coordinates.adjustLongitude(10);
        this.coordinates.adjustHeight(2);
        break;
      case "RAIN":
        this.coordinates.adjustLongitude(5);
        break;
      case "FOG":
        this.coordinates.adjustLongitude(1);
        break;
      case "SNOW":
        this.coordinates.adjustHeight(-7);
        break;
    }
    if (this.coordinates.getHeight() <= 0) {
      this.weatherTower.unregister(this);
    }
  }
}