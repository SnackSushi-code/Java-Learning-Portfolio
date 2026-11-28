import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class SimulationApp {

    private List<Server> servers;
    private LoadBalancer balancer;
    private boolean running;
    private Scanner scanner;
    private ResultLogger logger;

    public SimulationApp() {
        servers = new ArrayList<>();
        scanner = new Scanner(System.in);
        logger = new ResultLogger("StreamingOutputs.txt");
        running = true;
    }

    public static void main(String[] args) {
        new SimulationApp().startSimulation();
    }

    public void startSimulation() {
        setupServers();
        setupPolicy();
        runMenu();
    }

    private void setupServers() {
        int count = getValidInt("How many servers would you like to create? (1-10) ", 1, 10);

        for (int i = 1; i <= count; i++) {
            servers.add(new Server(i, 100));
        }
    }

    private void setupPolicy() {
        int choice = getValidInt("Sequential (1) or Lowest Load (2): ", 1, 2);

        RoutingPolicy p = (choice == 1)
                ? new SequentialPolicy()
                : new LowestLoadPolicy();

        balancer = new LoadBalancer(servers, p, logger);
    }

    private void runMenu() {
        while (running) {
            displayMenu();
            int option = getValidInt("Choice: ", 1, 3);
            handleOption(option);
        }
    }

    private void handleOption(int option) {
        if (option == 1) sendRequest();
        else if (option == 2) balancer.displayServerLoads();
        else stopSimulation();
    }

    private void sendRequest() {
        Request r = generateRequest();

        System.out.println("Request: " + r.getType());
        System.out.println("Cost: " + r.getCost());

        balancer.handleRequest(r);
    }

    private Request generateRequest() {
        Random rand = new Random();
        int id = rand.nextInt(1000);
        int t = rand.nextInt(3);

        if (t == 0) return new VideoSegment(id);
        if (t == 1) return new Metadata(id);
        return new Login(id);
    }

    private int getValidInt(String msg, int min, int max) {
        while (true) {
            try {
                System.out.print(msg);
                int v = Integer.parseInt(scanner.nextLine());

                if (v < min || v > max) {
                    System.out.println("Range error");
                } else return v;

            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n1.Send 2.View 3.Exit");
    }

    private void stopSimulation() {
        running = false;

        balancer.logFinalSummary();
        logger.writeToFile();

        System.out.println("Outputs have been put into a text file.");
    }
}
