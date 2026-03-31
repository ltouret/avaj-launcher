import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// TODO check if we cant open the file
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

    // ? needed?
    // public String getLog() {
    //     return logBuilder.toString();
    // }

    // This throws IOException so main can catch it
    public void writeToFile() throws IOException {
        String logContent = logBuilder.toString();
        if (logContent.isEmpty()) {
            // System.out.println("Log is empty, nothing to write to file.");
            return;
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.print(logContent);
        }
    }
}