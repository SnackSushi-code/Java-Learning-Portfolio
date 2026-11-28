class Metadata extends Request {
    private int size;

    public Metadata(int id) {
        super(id, 20);
        size = 5;
    }

    public String getType() { return "Metadata"; }
    public int getSize() { return size; }
}