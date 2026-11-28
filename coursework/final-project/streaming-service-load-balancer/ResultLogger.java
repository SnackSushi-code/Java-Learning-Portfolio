import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class ResultLogger {
    private String filename;
    private ArrayList<String> logs;

    public ResultLogger(String filename) {
        this.filename = filename;
        logs = new ArrayList<>();
    }

    public void log(String message) {
        logs.add(message);
    }

    public void writeToFile() {
        try {
            FileWriter writer = new FileWriter(filename);

            for (String log : logs) {
                writer.write(log + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("File error.");
        }
    }
}