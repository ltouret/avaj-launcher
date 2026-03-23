import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
// import Coordinates;
// import fr.fortytwo.avaj.Coordinates;
// import Coordinates.java

public class HelloWorld {
    public static boolean isNumeric(String str) {
        // \\d+ means: "Match one or more digits, and nothing else."
        return str != null && str.matches("\\d+");
    }

    public static void parseData(String line) {
        // TODO implement parsing first line of scenario file, which should be the
        // number of simulations to run
        String[] myArray = line.split("\\s+"); // Split on one or more whitespace characters
        // ? maybe do tabs too? "\\s+" should handle that as well
        if (myArray.length < 5 || myArray.length > 5) {
            System.err.println("Invalid line format: " + line);
            return;
        }
        System.out.println("Parsed data:" + myArray.length + " elements");
        String name, type;
        int longitude, latitude, height;

        // TODO print specific error messages for each type of error (missing fields, non-numeric coordinates, etc.)
        if (myArray[0].isEmpty() || myArray[1].isEmpty()) {
            System.err.println("Invalid line format: " + line);
            return;
        }
        type = myArray[0];
        name = myArray[1];
        if (isNumeric(myArray[2]) && isNumeric(myArray[3]) && isNumeric(myArray[4])) {
            longitude = Integer.parseInt(myArray[2]);
            latitude = Integer.parseInt(myArray[3]);
            height = Integer.parseInt(myArray[4]);
        } else {
            System.err.println("Invalid number format: " + line);
            return;
        }

        if (height < 0) {
            System.err.println("Height cannot be negative: " + line);
            return;
        } else if (height > 100) {
            System.err.println("Height cannot be greater than 100: " + line);
            return;
        }

        if (longitude < 0 || latitude < 0) {
            System.err.println("Longitude and latitude cannot be negative: " + line);
            return;
        }

        if (type.equals("Baloon") || type.equals("Helicopter") || type.equals("JetPlane")) {
            // valid type
        } else {
            System.err.println("Invalid type: " + line);
            return;
        }

        new Coordinates(longitude, latitude, height);

        System.out.println(name + " " + type + " " + longitude + " " + latitude + " " + height);
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java -cp bin fr.fortytwo.avaj.Main <scenario_file>");
            return;
        }
        System.out.println("Hello, " + args[0] + "!");
        String file = args[0];

        // This is a "Try-with-Resources" block.
        // It automatically closes the reader even if the code crashes!
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                System.out.println("Read line: " + currentLine);
                parseData(currentLine);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}