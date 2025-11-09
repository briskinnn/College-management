package daniel_dzyuba_ron_briskin;

import java.io.Serializable;

public class ProfessorLecturer extends DoctorLecturer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String grantingInstitution;

    public ProfessorLecturer(String lecturer_Name, String id, Title title, String degree_Name, Boolean lecturers_Department, String department_Name, int salary, String grantingInstitution) {
        super(lecturer_Name, id, title, degree_Name, lecturers_Department, department_Name, salary);
        this.grantingInstitution = grantingInstitution;
    }

    public String getGrantingInstitution() {
        return grantingInstitution;
    }

    public void setGrantingInstitution(String grantingInstitution) {
        this.grantingInstitution = grantingInstitution;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.delete(sb.length() - 1, sb.length());  // Remove the last '}'
        sb.append(", grantingInstitution='").append(grantingInstitution).append("'}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof ProfessorLecturer)) return false;
        ProfessorLecturer other = (ProfessorLecturer) obj;
        return grantingInstitution.equals(other.grantingInstitution);
    }
} 