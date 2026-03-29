// import java.io.IOException;

public class JetPlane extends Aircraft {
  public JetPlane(Long p_id, String p_name, Coordinates p_coordinate) {
    super(p_id, p_name, p_coordinate);
  }

  public void updateConditions() {
    // To be implemented in the specific aircraft classes (Baloon, JetPlane, Helicopter)
  }
}