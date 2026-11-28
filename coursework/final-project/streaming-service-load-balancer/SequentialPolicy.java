import java.util.List;

class SequentialPolicy extends RoutingPolicy {
    private int index = 0;

    public Server select(List<Server> servers) {
        Server s = servers.get(index);
        index = (index + 1) % servers.size();
        return s;
    }

    public String getPolicyName() {
        return "SequentialPolicy";
    }
}