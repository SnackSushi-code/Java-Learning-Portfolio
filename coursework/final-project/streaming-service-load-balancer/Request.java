abstract class Request {
    private int id;
    private int cost;
    private long timestamp;

    public Request(int id, int cost) {
        this.id = id;
        this.cost = cost;
        this.timestamp = System.currentTimeMillis();
    }

    public int getCost() { return cost; }
    public int getId() { return id; }
    public long getTimestamp() { return timestamp; }

    public void setTimestamp(long t) { timestamp = t; }

    public abstract String getType();
}