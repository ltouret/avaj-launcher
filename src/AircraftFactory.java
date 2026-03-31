// import java.io.IOException;

// TODO remove the println
public class AircraftFactory {
    private static AircraftFactory aircraftFactory = null;
    private static Long idCounter = 1L;

    private AircraftFactory() {}

    public static AircraftFactory getFactory() {
        if (aircraftFactory == null) {
            aircraftFactory = new AircraftFactory();
        }
        return aircraftFactory;
    }

    // TODO throw exception if type is unknown and create a custom exception class
    // for that
    public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) {
        switch (p_type.toUpperCase()) {
            case "BALLOON":
                // System.out.println(p_name + " " + p_type + " " + p_coordinates.getLongitude() + " " + p_coordinates.getLatitude() + " " + p_coordinates.getHeight());
                return new Baloon(idCounter++, p_name, p_coordinates);
            case "JETPLANE":
                // System.out.println(p_name + " " + p_type + " " + p_coordinates.getLongitude() + " " + p_coordinates.getLatitude() + " " + p_coordinates.getHeight());
                return new JetPlane(idCounter++, p_name, p_coordinates);
            case "HELICOPTER":
                // System.out.println(p_name + " " + p_type + " " + p_coordinates.getLongitude() + " " + p_coordinates.getLatitude() + " " + p_coordinates.getHeight());
                return new Helicopter(idCounter++, p_name, p_coordinates);
            default:
                System.out.println("Unknown aircraft type: " + p_type);
                return null;
        }
    }
}