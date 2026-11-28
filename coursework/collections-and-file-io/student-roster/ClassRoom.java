public class ClassRoom {
    private StudentSec2 [] [] room;
    
    // construtor 
    public ClassRoom()
    {
        room = new StudentSec2[3][4];
    }

    //overload the constructor

    public ClassRoom ( int numRows, int numCols)
    {
     if (numRows <= 0 || numCols <= 0)
     {
        room = new StudentSec2 [3][4];
     }
     else
     {
        room = new StudentSec2 [numRows][numCols];
     }
    }

    public int getNumRows()
    {
        return room.length;
    }
    public int getNumCols(int row)
    {
        if (row < 0 || row >= room.length)
        {
            return 0;
        }
        return room[row].length;
    }

    public void addStudent(StudentSec2 student, int row, int col)
    {
        if(student == null)
        {
            return;
        }
        if (row < 0 || row >= room.length)
        {
            return;
        }
        if (col < 0 || col >= room[row].length)
        {
            return;
        }
        if (room[row][col] != null)
        {
            return;
        }
        room[row][col] = student; 
    }
    public StudentSec2 getStudentByPosition ( int row, int col)
    {
        if (row < 0 || row >= room.length)
        {
            return null;
        }
        if (col < 0 || col >= room[row].length)
        {
            return null;
        }
        return room[row][col];
    }

    public StudentSec2 getStudentByID (int id)
    {
       for (int row = 0; row < room.length; row++)
       {
            for (int col = 0; col < room[row].length; col++)
            {
                StudentSec2 stu = room[row][col];
                if(stu != null && stu.getStudentID()==id)
                {
                    return stu;
                }
            }
       }
    
    return null;
    }
        public StudentSec2 removeStudentByPosition (int row, int col)
        {
            if (row < 0 || row >= room.length)
            {
                return null;
            }
            if (col < 0 || col >= room[row].length)
            {
                return null;
            }
            StudentSec2 stu = room[row][col];
            room[row][col]=null;
            return stu;
        }
        public StudentSec2 removeStudentByID (int id)
        {
            for (int row = 0; row < room.length; row++)
            {
                for (int col = 0; col < room.length; col++)
                {
                    StudentSec2 stu = room[row][col];
                    if(stu != null && stu.getStudentID() == id)
                    {
                        room[row][col] = null;
                        return stu;
                    }
                }
            }
            return null;
        }



}
