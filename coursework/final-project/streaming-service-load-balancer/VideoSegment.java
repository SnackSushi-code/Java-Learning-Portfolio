class VideoSegment extends Request {
    private int duration;

    public VideoSegment(int id) {
        super(id, 50);
        duration = 10;
    }

    public String getType() { return "VideoSegment"; }
    public int getDuration() { return duration; }
}