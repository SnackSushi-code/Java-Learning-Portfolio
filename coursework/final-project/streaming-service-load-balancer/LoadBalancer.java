import java.util.List;

class LoadBalancer {

    private List<Server> servers;
    private RoutingPolicy policy;
    private int totalRequests;
    private int droppedRequests;
    private ResultLogger logger;

   public LoadBalancer(List<Server> servers,
                    RoutingPolicy policy,
                    ResultLogger logger) 
    {
    this.servers = servers;
    this.policy = policy;
    this.logger = logger;
    totalRequests = 0;
    droppedRequests = 0;
    logger.log("Selected Policy: " + policy.getPolicyName());
   }

    public Server routeRequest(Request r) {
        return policy.select(servers);
    }

    public boolean handleRequest(Request r) {
        totalRequests++;

        Server s = routeRequest(r);

        String msg = "Request " + r.getId() +
                " (" + r.getType() + ") -> Server " + s.getId();

        System.out.println("Routing " + r.getType()
                + " request (ID " + r.getId()
                + ", Cost: " + r.getCost()
                + ") to Server " + s.getId());

        if (s.canAccept(r)) {
            s.process(r);

            System.out.println("Server " + s.getId()
                    + " processed request.");

            logger.log(msg + " [PROCESSED]");
            return true;
        } else {
            droppedRequests++;

            System.out.println("Server " + s.getId()
                    + " is FULL -> Request DROPPED");

            logger.log(msg + " [DROPPED]");
            return false;
        }
    }

    public void displayServerLoads() {
        for (Server s : servers) {
            System.out.println("Server " + s.getId()
                    + ": " + s.getCurrentLoad());
        }
    }

    public void logFinalSummary() {
        logger.log("\n=== FINAL SERVER SUMMARY ===");

        for (Server s : servers) {
            logger.log(s.getSummary());
        }
    }
}