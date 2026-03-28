// import java.io.IOException;

public class Helicopter extends Aircraft {
  protected Long id;
  protected String name;
  protected Coordinates coordinates;

  protected Helicopter(Long p_id, String p_name, Coordinates p_coordinate) {
    super(p_id, p_name, p_coordinate);
  }

  public void updateConditions() {
    // To be implemented in the specific aircraft classes (Baloon, JetPlane, Helicopter)
  }

  // public void registerTower(WeatherTower p_tower);
}