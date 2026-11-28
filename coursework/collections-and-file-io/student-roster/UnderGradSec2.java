public class UnderGradSec2 extends StudentSec2 {
private String classification;
public UnderGradSec2(int id, String first, String last) {
super(id, first, last);
classification = "Unknown";
}
public void setClassification(String classify) {
if (classify == null || classify.isBlank()) {
return;
}
if (!classify.equalsIgnoreCase("Freshman") && !
classify.equalsIgnoreCase("Sophomore") && !classify.equalsIgnoreCase("Junior") && !
classify.equalsIgnoreCase("Senior")) {
return;
}
classification = classify;
}
public String getClassification() {
return classification;
}
public String toString() {
return super.toString() + " " + classification;
}
//test main
public static void main(String[] args) {
UnderGradSec2 stu = new UnderGradSec2(1234, "Jerry", "Lewis");
stu.setClassification("Junior");
System.out.println(stu);
}
}