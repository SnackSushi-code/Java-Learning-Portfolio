public abstract class StudentSec2 {
private int studentID;
private String firstName;
private String lastName;
private double gpa;
public StudentSec2(int id, String first, String last) {
if (id <= 0) {
id = 0;
}
studentID = id;
if (first == null || first.isBlank()) {
first = "Unknown";
}
firstName = first;
if (last == null || last.isBlank()) {
last = "Unknown";
}
lastName = last;
gpa = 0;
}
//setters are methods that are used for setting attributes
public void setStudentID(int id) {
if (id <= 0) {
return;
}
studentID = id;
}
public void setName(String first, String last) {
if (first == null || first.isBlank()) {
return;
}
if (last == null || last.isBlank()) {
return;
}
firstName = first;
lastName = last;
}
public void setGPA(double gpa) {
if (gpa < 0 || gpa > 4) {
return;
}
this.gpa = gpa;
}
//getters: return the values in the attributes
public int getStudentID() {
return studentID;
}
public String getFirstName() {
return firstName;
}
public String getLastName() {
return lastName;
}
public String getFullName() {
return firstName + " " + lastName;
}
public double getGPA() {
return gpa;
}
//support methods
public boolean isOnDeansList() {
return gpa > 3.5;
}
public String toString() {
return studentID + ": " + getFullName();
}
}