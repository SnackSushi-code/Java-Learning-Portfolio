
import java.util.ArrayList;

class Server {
    private int id;
    private int capacity;
    private int currentLoad;
    private int processedRequests;
    private ArrayList<String> handledRequests;

    public Server(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        currentLoad = 0;
        processedRequests = 0;
        handledRequests = new ArrayList<>();
    }

    public boolean canAccept(Request r) {
        return currentLoad + r.getCost() <= capacity;
    }

    public void process(Request r) {
        currentLoad += r.getCost();
        processedRequests++;
        handledRequests.add(r.getType());
        printProcessing(r);
        printLatency();
    }

    private void printProcessing(Request r) {
        System.out.println("Processing " + r.getType()
                + " (Cost: " + r.getCost() + ")");
    }

    private void printLatency() {
        int latency = 50 + (int)(Math.random() * 251);
        System.out.println("Latency: " + latency + " ms");
    }

    public int getCurrentLoad() { return currentLoad; }
    public int getId() { return id; }

    public String getSummary() {
        String result = "Server " + id + " handled: ";

        if (handledRequests.isEmpty()) {
            result += "No requests\n";
        } else {
            for (String req : handledRequests) {
                result += req + " ";
            }
            result += "\n";
        }

        int remaining = capacity - currentLoad;

        result += "Used: " + currentLoad + " / " + capacity
                + " | Remaining: " + remaining + "\n";

        return result;
    }
}