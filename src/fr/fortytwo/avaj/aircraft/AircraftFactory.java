package fr.fortytwo.avaj.aircraft;

import java.io.IOException;

public class AircraftFactory {
    private static AircraftFactory aircraftFactory = null;
    private static long idCounter = 1L;

    private AircraftFactory() {
    }

    public static AircraftFactory getFactory() {
        if (aircraftFactory == null) {
            aircraftFactory = new AircraftFactory();
        }
        return aircraftFactory;
    }

    public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) throws IOException {
        switch (p_type.toUpperCase()) {
            case "BALLOON":
                return new Balloon(idCounter++, p_name, p_coordinates);
            case "JETPLANE":
                return new JetPlane(idCounter++, p_name, p_coordinates);
            case "HELICOPTER":
                return new Helicopter(idCounter++, p_name, p_coordinates);
            default:
                throw new IOException("Unknown aircraft type: " + p_type);
        }
    }
}