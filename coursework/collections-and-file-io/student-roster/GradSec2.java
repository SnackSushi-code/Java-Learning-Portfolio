
public class GradSec2 extends StudentSec2 {

    private String thesisTopic;
    private boolean hasDoneThesis;

    public GradSec2(int id, String first, String last) {
        super(id, first, last);
        thesisTopic = "Unknown";
        hasDoneThesis = false;
    }

    public void setThesisTopic(String topic) {
        if (topic == null || topic.isBlank()) {
            return;
        }
        thesisTopic = topic;
    }

    public void doneThesis() {
        if (thesisTopic.equalsIgnoreCase("Unknown")) {
            return;
        }
        hasDoneThesis = true;
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    public boolean isThesisDone() {
        return hasDoneThesis;
    }

    public String toString() {
        return super.toString() + " " + (hasDoneThesis ? "Has done thesis" : "Has not done thesis");
    }

    //test main
    public static void main(String[] args) {
        GradSec2 grad = new GradSec2(12134, "John", "James");
        System.out.println(grad);
        grad.setThesisTopic("AI in Secondary Education");
        grad.doneThesis();

        System.out.println(grad);

    }
}
