// import java.io.IOException;

// TODO add WeatherTower here after
public class Aircraft implements Flyable {
  protected Long id;
  protected String name;
  protected Coordinates coordinates;

  protected Aircraft(Long p_id, String p_name, Coordinates p_coordinate) {
    this.id = p_id;
    this.name = p_name;
    this.coordinates = p_coordinate;
  }

  public void updateConditions() {
    // To be implemented in the specific aircraft classes (Baloon, JetPlane, Helicopter)
  }

  // public void registerTower(WeatherTower p_tower);
}