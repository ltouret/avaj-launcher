import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// ? will be used later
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
        // \\d+ means: "Match one or more digits, and nothing else."
        return str != null && str.matches("\\d+");
    }

    private boolean isValidType(String str) {
        str = str.toUpperCase();
        return str.equals("BALLOON") || str.equals("HELICOPTER") || str.equals("JETPLANE");
    }

    private boolean isValidCoordinates(int longitude, int latitude, int height) {
        if (longitude < 0 || latitude < 0) {
            System.err.println("Longitude and latitude cannot be negative: " + longitude + ", " + latitude);
            return false;
        }
        if (height < 0) {
            System.err.println("Height cannot be negative: " + height);
            return false;
        }
        if (height > 100) {
            System.err.println("Height cannot be greater than 100: " + height);
            return false;
        }
        return true;
    }

    // ? quit program if any of the parsing fails
    //TODO must be positive, what happens if its 0?
    private void parseFirstLine(String line) {
        if (!isNumeric(line)) {
            System.err.println("First line must be a number: " + line);
            return;
        }
        System.out.println("Parsed simulations: " + line);
        this.simulations = Integer.parseInt(line);
    }

    private void parseData(String line) {
        String[] myArray = line.split("\\s+"); // Split on one or more whitespace characters
        // ? maybe do tabs too? "\\s+" should handle that as well
        if (myArray.length < 5 || myArray.length > 5) {
            System.err.println("Invalid line format: " + line);
            return;
        }
        // System.out.println("Parsed data:" + myArray.length + " elements");

        String name, type;
        int longitude, latitude, height;

        type = myArray[0];
        name = myArray[1];

        if (type.isEmpty() || name.isEmpty()) {
            System.err.println("Invalid line format: " + line);
            return;
        }

        if (!isValidType(type)) {
            System.err.println("Invalid type: " + line);
            return;
        }

        if (isNumeric(myArray[2]) && isNumeric(myArray[3]) && isNumeric(myArray[4])) {
            longitude = Integer.parseInt(myArray[2]);
            latitude = Integer.parseInt(myArray[3]);
            height = Integer.parseInt(myArray[4]);
        } else {
            System.err.println("Invalid number format: " + line);
            return;
        }

        if (!isValidCoordinates(longitude, latitude, height)) {
            // System.err.println("Invalid coordinates: " + line);
            return;
        }

        Coordinates coordinates = new Coordinates(longitude, latitude, height);
        AircraftFactory factory = AircraftFactory.getFactory();
        Flyable flyable = factory.newAircraft(type, name, coordinates);
        System.out.println("Created flyable: " + type + " " + name + " at (" + longitude + ", " + latitude + ", " + height + ")");
        aircrafts.add(flyable);
    }

    public void parseFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String currentLine = reader.readLine();
            if (currentLine == null) {
                // ! throw error if the file is empty
                System.err.println("File is empty: " + fileName);
                return;
            }
            currentLine = currentLine.trim();
            parseFirstLine(currentLine);
            while ((currentLine = reader.readLine()) != null) {
                currentLine = currentLine.trim();
                if (currentLine.isEmpty()) {
                    continue; // Skip empty lines
                }
                System.out.println("Read line: " + currentLine);
                parseData(currentLine);
            }
            // ! Throw a specific error that will be catched over the main method and print
            // a specific error message
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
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