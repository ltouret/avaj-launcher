package fr.fortytwo.avaj.aircraft;

public class Aircraft extends Flyable {
  protected Long id;
  protected String name;
  protected Coordinates coordinates;

  protected Aircraft(Long p_id, String p_name, Coordinates p_coordinate) {
    this.id = p_id;
    this.name = p_name;
    this.coordinates = p_coordinate;
  }

  @Override
  public String identify() {
    return this.getClass().getSimpleName() + "#" + this.name + "(" + this.id + ")";
  }

  @Override
  public void updateConditions() {
    // To be implemented in the specific aircraft classes (Baloon, JetPlane,
    // Helicopter)
  }
}