import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// TODO create the different error types
// for the different parsing errors 
// (invalid format, missing fields, etc.) and throw them in the parseData method, 
// then catch them in the main method and print specific error messages for each type of error

public class Parser {
    private int simulations;
    private List<Flyable> aircrafts = new ArrayList<>();

    private boolean isNumeric(String str) {
        return str != null && str.matches("^\\+?\\d+$");
    }

    private boolean isValidType(String str) {
        if (str == null) {
            return false;
        }
        str = str.toUpperCase();
        return str.equals("BALLOON") || str.equals("HELICOPTER") || str.equals("JETPLANE");
    }

    private void isValidCoordinates(int longitude, int latitude, int height) throws IOException {
        if (longitude < 0 || latitude < 0) {
            throw new IOException("Longitude and latitude cannot be negative: " + longitude + ", " + latitude);
        }
        if (height < 0) {
            throw new IOException("Height cannot be negative: " + height);
        }
        if (height > 100) {
            throw new IOException("Height cannot be greater than 100: " + height);
        }
    }

    // TODO must be positive, what does the code if its 0?
    private void parseFirstLine(String line) throws IOException {
        if (!isNumeric(line)) {
            throw new IOException("First line must be a positive number: " + line);
        }
        System.out.println("Parsed simulations: " + line);
        this.simulations = Integer.parseInt(line);
    }

    private void parseData(String line) throws IOException {
        String[] myArray = line.split(" ", -1);
        if (myArray.length != 5) {
            throw new IOException("Invalid line format: " + line);
        }

        String name, type;
        int longitude, latitude, height;

        type = myArray[0];
        name = myArray[1];

        if (name.isEmpty()) {
            throw new IOException("Invalid line format: " + line);
        }

        if (!isValidType(type)) {
            throw new IOException("Invalid type: " + line);
        }

        if (isNumeric(myArray[2]) && isNumeric(myArray[3]) && isNumeric(myArray[4])) {
            longitude = Integer.parseInt(myArray[2]);
            latitude = Integer.parseInt(myArray[3]);
            height = Integer.parseInt(myArray[4]);
            isValidCoordinates(longitude, latitude, height);
        } else {
            throw new IOException("1Invalid coordinates: " + line);
        }

        Coordinates coordinates = new Coordinates(longitude, latitude, height);
        AircraftFactory factory = AircraftFactory.getFactory();
        Flyable flyable = factory.newAircraft(type, name, coordinates);
        System.out.println(
                "Created flyable: " + type + " " + name + " at (" + longitude + ", " + latitude + ", " + height + ")");
        aircrafts.add(flyable);
    }

    // TODO add more specific error messages for each type of error (invalid format,
    // missing fields, etc.)
    public void parseFile(String fileName) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String currentLine = reader.readLine();
            if (currentLine == null) {
                throw new IOException("File is empty");
            }

            parseFirstLine(currentLine);

            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.isBlank()) {
                    throw new IOException("File contains blank line");
                }
                parseData(currentLine);
            }
        }
    }

    public int getSimulations() {
        return this.simulations;
    }

    public List<Flyable> getAircrafts() {
        System.out.println("Returning list of aircrafts: " + this.aircrafts.size() + " aircraft(s)");
        return this.aircrafts;
    }
}