import java.util.ArrayList;
public class TestStudentSec2 {
    
    public static void main(String[] args){
        
        StudentSec2 student1 = new GradSec2(1234, "Jeffery", "Epipen");  //left side is the type right side is the method

 //A constuctor is a special method that has the same name as the class but no return type not even void. (Void is an actual return type as im not returing anything)   
 //IF you do not explicitly define ANY constructor in your class, Java will give you  a default constructor that has no parameters
        student1.setGPA(3.9);
        

        System.out.println("ID: "+ student1.getStudentID());
        System.out.printf("Name: %s %s\n",student1.getFirstName(),student1.getLastName());
        student1.getLastName();
        System.out.printf("GPA: %.1f\n",student1.getGPA());
        if  (student1.isOnDeansList())
        {
            System.out.println("Student is on the Dean's List");
        }
        else
        {
            System.out.println("Student is not on the Dean's List");
        }

        GradSec2 grad = (GradSec2) student1; //casting student1 to a GradSec2 object
        grad.setThesisTopic("Comic Book Heroes");
        grad.doneThesis();

        System.out.println(student1); //this will call the toString method of the GradSec2 class because student1 is actually a GradSec2 object


        StudentSec2 student2 = new UnderGradSec2(2345, "Ho lee", "Sheet");
        student2.setGPA(2.5);

        UnderGradSec2 undergrad = (UnderGradSec2) student2; //casting student2 to an UnderGradSec2 object
        undergrad.setClassification("Sophomore");

        System.out.println(student2); //this will call the toString method of the UnderGradSec2 class because student2 is actually an UnderGradSec2 object

        ArrayList<StudentSec2> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        
        System.out.println("*".repeat(30));
        for (int i = 0; i < students.size(); i++)
        {
            StudentSec2 Stus = students.get(i); 
            System.out.println(Stus);
            System.out.printf("GPA: %.1f\n", Stus.getGPA());
                if (Stus instanceof GradSec2)
                {
                    GradSec2 gradStudent = (GradSec2) Stus; 
                    System.out.println(gradStudent.getThesisTopic());
                    System.out.println(gradStudent.isThesisDone()? "Has done thesis" : "Has not done thesis");
                }
                else
                {
                    UnderGradSec2 under = (UnderGradSec2) Stus;
                    System.out.println(under.getClassification());
                }
        }



    }
}
