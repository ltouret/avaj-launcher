// import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java fr.fortytwo.avaj.Main <scenario.txt>");
            return;
        }

        // try {
        Parser parser = new Parser();
        parser.parseFile(args[0]);
        // } catch (IOException e) {
        // System.err.println("Error reading file: " + e.getMessage());
        // }
        {
            
        }
    }
}