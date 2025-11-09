package daniel_dzyuba_ron_briskin;

import java.util.ArrayList;
import java.io.Serializable;

public class Department implements Serializable {
    private static final long serialVersionUID = 1L;
    private String department_Name;
    private int student_Amount;
    private ArrayList<Lecturer> lecturers;

    public Department(String department_Name, int student_Amount, ArrayList<Lecturer> lecturers) {
        this.department_Name = department_Name;
        this.student_Amount = student_Amount;
        this.lecturers = lecturers;
    }

    public String getDepartment_Name() { return department_Name; }
    public int getStudent_Amount() { return student_Amount; }
    public ArrayList<Lecturer> getLecturers() { return lecturers; }

    public void setDepartment_Name(String department_Name) { this.department_Name = department_Name; }
    public void setStudent_Amount(int student_Amount) { this.student_Amount = student_Amount; }
    public void setLecturers(ArrayList<Lecturer> lecturers) { this.lecturers = lecturers; }

}
