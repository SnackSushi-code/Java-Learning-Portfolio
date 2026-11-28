

import java.util.ArrayList;

public class StudentDatabaseSec2 {
    private ArrayList < StudentSec2> students;

    public StudentDatabaseSec2()
    {
        students = new ArrayList<>();
    }

    public int getNumberOfStudents()
    {
        return students.size();
    }

    public void addStudent(StudentSec2 student)
    {
        if (student == null)
        {
            return;
        }
        int pos = getPositionOfStudent(student.getStudentID());
        if (pos != -1) // the student is already there
        {
            return;
        }
        students.add(student);
    }
    public int getPositionOfStudent(int id) 
    {
        for (int i = 0 ; i < students.size();i++)
        {
            StudentSec2 stu = students.get(i);
            if(id == stu.getStudentID())
            {
                return i;
            }
        }
        return id;
    }
    public StudentSec2 getStudentByPosition (int pos)
    {
        if (pos < 0 || pos >= students.size())
        {
            return null;
        }

        return students.get(pos);
    }

    public StudentSec2 getStudentByID ( int id)
    {
        if (id <= 0)
        {
            return null;
        }
        int position = getPositionOfStudent(id);
        if (position == -1) // not there
    {
        return null;
    }

    return students.get(position);

}

public StudentSec2 removeStudentByID (int id)
{
    if (id <= 0)
    {
        return null;
    }
    int position = getPositionOfStudent(id);
        if (position == -1) // not there
    {
        return null;
    }

    return students.remove(position);
}


 public StudentSec2 removeStudentByPosition (int pos)
 {
    if (pos < 0 || pos >= students.size())
    {
        return null;
    }

    return students.remove(pos);
 }

//test main 
 
     
 










}



