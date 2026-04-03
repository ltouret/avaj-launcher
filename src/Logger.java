import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {
    private static Logger logger = null;
    private StringBuilder logBuilder = new StringBuilder();
    private static final String filename = "simulation.txt";

    private Logger() {
    }

    public static Logger getLogger() {
        if (logger == null) {
            logger = new Logger();
        }
        return logger;
    }

    public void log(String message) {
        System.out.println(message);
        logBuilder.append(message).append("\n");
    }

    public void writeToFile() throws IOException {
        String logContent = logBuilder.toString();
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.print(logContent);
        }
    }
}