import java.util.List;

abstract class RoutingPolicy {
    public abstract Server select(List<Server> servers);
    public abstract String getPolicyName();
}
