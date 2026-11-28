
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
public class RosterApp2Sec2 {
public static void main(String[] args) {
RosterApp2Sec2 app = new RosterApp2Sec2();
app.runApp();
}
public void runApp() {
//This is what drives the application.
Scanner scan = new Scanner(System.in);
StudentDatabaseSec2 stuBase = new StudentDatabaseSec2();
loadDataFromFile("studentDataSec2.csv", stuBase);
ClassRoom classRoom = new ClassRoom(2, 3);
int choice = 0;
do {
choice = menu(scan);
processChoice(scan, choice, stuBase, classRoom);
} while (choice != 99);
scan.close();
}
public void loadDataFromFile(String filename, StudentDatabaseSec2 stuBase) 
{
   try
   {
    Scanner fileHandle = new Scanner(new File(filename));
    while(fileHandle.hasNext())
    {
        String line = fileHandle.nextLine();
        String[] lineParts = line.split(",");
        int id = Integer.parseInt(lineParts[1]);
        double gpa = Double.parseDouble(lineParts[4]);
        StudentSec2 stu = null; 
        if (lineParts[0].equalsIgnoreCase("G"))
        {
            GradSec2 grad = new GradSec2(id, lineParts[2], lineParts[3]);
            grad.setGPA(gpa);
            stu = grad;
        }
        else if (lineParts[0].equalsIgnoreCase("U"))
        {
            UnderGradSec2 under = new UnderGradSec2(id, lineParts[2], lineParts[3]);
            under.setGPA(gpa);
            under. setClassification(lineParts[5]);
            stu = under;
        }
        else 
    {
        continue;
    }
    stuBase.addStudent(stu);
    } 
    fileHandle.close();
    }
   catch(FileNotFoundException e)
   {
    System.out.println(e.getMessage());
   }  
}   

public int menu(Scanner scan) {
String message = """
(1) Add student to roster
(2) Find student on roster
(3) Remove student from roster
(4) List roster
(5) Write roster report
(6) Add student to class
(7) Display class layout
(99) Quit program
""";
System.out.println(message);
String choiceStr = scan.nextLine();
int choice = Integer.parseInt(choiceStr);
return choice;
}
public void processChoice(Scanner scan, int choice, StudentDatabaseSec2
stuBase, ClassRoom classRoom) {
switch (choice) {
case 1:
addStudent(scan, stuBase);
break;
case 2:
findStudent(scan, stuBase);
break;
case 3:
removeStudent(scan, stuBase);
break;
case 4:
listRoster(stuBase);
break;
case 5: writeReport("rosterReport.txt", stuBase);
break;
case 6:
addStudentToRoom(scan, stuBase, classRoom);
break;
case 7:
displayRoomLayout(classRoom);
break;
case 99:
System.out.println("Bye!");
break;
default:
System.out.println("Invalid choice");
}
}
public void addStudent(Scanner scan, StudentDatabaseSec2 stuBase) {
System.out.print("Enter student's ID: ");
String idStr = scan.nextLine();
int id = Integer.parseInt(idStr);
StudentSec2 stu = stuBase.getStudentByID(id);
if (stu != null) {
System.out.println("Student is already on roster.");
return;
}
System.out.print("Enter student's first name: ");
String first = scan.nextLine();
System.out.print("Enter student's last name: ");
String last = scan.nextLine();
System.out.print("Enter G for grad or U for undergrad: ");
String answer = scan.nextLine();
if (answer.equalsIgnoreCase("G")) {
stu = new GradSec2(id, first, last);
} else {
stu = new UnderGradSec2(id, first, last);
}
System.out.print("Enter the student's gpa: ");
String gpaStr = scan.nextLine();
double gpa = Double.parseDouble(gpaStr);
stu.setGPA(gpa);
if (stu instanceof GradSec2) {
GradSec2 grad = (GradSec2) stu;
System.out.print("Enter thesis topic or just press enter: ");
String topic = scan.nextLine();
grad.setThesisTopic(topic);
System.out.print("Has student finished thesis? (Y/N) ");
answer = scan.nextLine();
if (answer.equalsIgnoreCase("Y")) {
grad.doneThesis();
}
} else {
UnderGradSec2 under = (UnderGradSec2) stu;
System.out.println("Enter the student's classification. (F/S/J/Sr) ");
answer = scan.nextLine();
switch (answer.toUpperCase()) {
case "F":
under.setClassification("Freshman");
break;
case "S":
under.setClassification("Sophomore");
break;
case "J":
under.setClassification("Junior");
break;
case "SR":
under.setClassification("Senior");
break;
}
}
stuBase.addStudent(stu);
}
public void findStudent(Scanner scan, StudentDatabaseSec2 stuBase) {
System.out.print("Enter student's ID: ");
String idStr = scan.nextLine();
int id = Integer.parseInt(idStr);
StudentSec2 stu = stuBase.getStudentByID(id);
if (stu == null) {
System.out.println("Student is not on roster.");
return;
}
displayStudentInfo(stu);
}
public void removeStudent(Scanner scan, StudentDatabaseSec2 stuBase) {
System.out.print("Enter student's ID: ");
String idStr = scan.nextLine();
int id = Integer.parseInt(idStr);
StudentSec2 stu = stuBase.removeStudentByID(id);
if (stu == null) {
System.out.println("Student is not on roster.");
return;
}
System.out.println("The following student was removed");
displayStudentInfo(stu);
}
public void listRoster(StudentDatabaseSec2 stuBase) {
System.out.println("Student Roster");
if (stuBase.getNumberOfStudents() == 0) {
System.out.println("No students on the roster");
return; //get out
}
for (int i = 0; i < stuBase.getNumberOfStudents(); i++) {
StudentSec2 stu = stuBase.getStudentByPosition(i);
displayStudentInfo(stu);
System.out.println("*".repeat(30));
}
}
public void displayStudentInfo(StudentSec2 stu) {
System.out.println("ID: " + stu.getStudentID());
System.out.println("Name: " + stu.getFullName());
System.out.printf("GPA: %.1f%n", stu.getGPA());
if (stu instanceof GradSec2) {
GradSec2 grad = (GradSec2) stu;
System.out.println("Graduate Student");
System.out.println("Thesis topic: " + grad.getThesisTopic());
System.out.println("Has done thesis? " + (grad.isThesisDone() ? "Y" :
"N"));
} else {
UnderGradSec2 under = (UnderGradSec2) stu;
System.out.println("Undergraduate Student");
System.out.println("Classification: " + under.getClassification());
}
}
public void addStudentToRoom(Scanner scan, StudentDatabaseSec2 stuBase,
ClassRoom classRoom) {
if (stuBase.getNumberOfStudents() == 0) {
System.out.println("No students on roster.");
return;
}
System.out.print("Enter student's ID: ");
String idStr = scan.nextLine();
int id = Integer.parseInt(idStr);
StudentSec2 stu = stuBase.getStudentByID(id);
if (stu == null) {
System.out.println("No student with that ID");
return;
}
StudentSec2 studentInClass = classRoom.getStudentByID(id);
if (studentInClass != null && stu.getStudentID() ==
studentInClass.getStudentID()) {
System.out.println("Student is already in class");
return;
}
boolean wasAdded = findPlaceForStudent(classRoom, stu);
if (wasAdded) {
System.out.println("Student was added to the class");
} else {
System.out.println("Unable to add student to class.");
}
}
public boolean findPlaceForStudent(ClassRoom room, StudentSec2 stu) {
for (int row = 0; row < room.getNumRows(); row++) {
for (int col = 0; col < room.getNumCols(row); col++) {
StudentSec2 studentAtPos = room.getStudentByPosition(row, col);
if (studentAtPos == null) {
room.addStudent(stu, row, col);
return true;
}
}
}
return false;
}
public void displayRoomLayout(ClassRoom room) {
System.out.println("Room Layout");
for (int row = 0; row < room.getNumRows(); row++) {
for (int col = 0; col < room.getNumCols(row); col++) {
StudentSec2 student = room.getStudentByPosition(row, col);
if (student == null) {
System.out.printf("%-6s ", "xxx");
} else {
System.out.printf("%-6d ", student.getStudentID());
}
}//inner for loop
System.out.println();
}//outer for loop
}
 public void writeReport(String filename, StudentDatabaseSec2 stuBase) 
{
 try (PrintWriter pw = new PrintWriter(filename)) 
 {
    pw.println("Roster Report");
    for (int i = 0; i < stuBase.getNumberOfStudents(); i++)
    {
        StudentSec2 stu = stuBase.getStudentByPosition(i);
    

    }
    pw.close();
 } catch (FileNotFoundException e) 
 {
    System.out.println();
 }
 
}
public void writeStudentInfo(StudentSec2 stu) {
pw.println("ID: " + stu.getStudentID());
pw.println("Name: " + stu.getFullName());
pw.printf("GPA: %.1f%n", stu.getGPA());
if (stu instanceof GradSec2) {
GradSec2 grad = (GradSec2) stu;
System.out.println("Graduate Student");
System.out.println("Thesis topic: " + grad.getThesisTopic());
System.out.println("Has done thesis? " + (grad.isThesisDone() ? "Y" :
"N"));
} else {
UnderGradSec2 under = (UnderGradSec2) stu;
System.out.println("Undergraduate Student");
System.out.println("Classification: " + under.getClassification());
}
}
}