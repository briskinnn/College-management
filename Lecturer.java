package daniel_dzyuba_ron_briskin;

import java.io.Serializable;

public class Lecturer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String lecturer_Name;
    private String id;
    private Title title;
    private String degree_Name;
    private int salary;
    private String lecturers_Department_Name;
    private Department department;

    public Lecturer(String lecturer_Name, String id, Title title, String degree_Name, Boolean lecturers_Department, String department_Name, int salary) {
        this.lecturer_Name = lecturer_Name;
        this.id = id;
        this.title = title;
        this.degree_Name = degree_Name;
        this.lecturers_Department_Name = department_Name;
        this.salary = salary;
    }

    public int getSalary() { return salary; }
    public String getLecturerName() { return lecturer_Name; }
    public String getId() { return id; }
    public Title getTitle() { return title; }
    public String getDegree_Name() { return degree_Name; }
    public String getLecturers_Department_Name() { return lecturers_Department_Name; }

    public void setSalary(int salary) { this.salary = salary; }
    public void setLecturer_Name(String lecturer_Name) { this.lecturer_Name = lecturer_Name; }
    public void setId(String id) { this.id = id; }
    public void setTitle(Title title) { this.title = title; }
    public void setDegree_Name(String degree_Name) { this.degree_Name = degree_Name; }
    public void setLecturers_Department_Name(String lecturers_Department_Name) { this.lecturers_Department_Name = lecturers_Department_Name; }

    @Override
    public String toString() {
        return "Lecturer{" +
               "name='" + lecturer_Name + '\'' +
               ", id='" + id + '\'' +
               ", title=" + title +
               ", degree='" + degree_Name + '\'' +
               ", department='" + lecturers_Department_Name + '\'' +
               ", salary=" + salary +
               '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Lecturer lecturer = (Lecturer) obj;
        return id.equals(lecturer.id);
    }
}
