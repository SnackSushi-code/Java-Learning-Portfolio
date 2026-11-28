import java.util.List;

class LowestLoadPolicy extends RoutingPolicy {

    public Server select(List<Server> servers) {
        Server best = servers.get(0);

        for (Server s : servers) {
            if (s.getCurrentLoad() < best.getCurrentLoad()) {
                best = s;
            }
        }
        return best;
    }

    public String getPolicyName() {
        return "LowestLoadPolicy";
    }
}