package daniel_dzyuba_ron_briskin;

import java.util.ArrayList;
import java.io.Serializable;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.FileInputStream;

class management implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Lecturer> lecturers;
    private ArrayList<Department> departments;
    private ArrayList<Committee> committees;

    public management() {
        this.lecturers = new ArrayList<>();
        this.departments = new ArrayList<>();
        this.committees = new ArrayList<>();
    }

    public ArrayList<Lecturer> getLecturers() { return lecturers; }
    public void setLecturers(ArrayList<Lecturer> lecturers) { this.lecturers = lecturers; }

    public ArrayList<Department> getDepartments() { return departments; }
    public void setDepartments(ArrayList<Department> departments) { this.departments = departments; }

    public ArrayList<Committee> getCommittees() { return committees; }
    public void setCommittees(ArrayList<Committee> committees) { this.committees = committees; }

    public Lecturer createLecturerFromInput(String name, String id, Title title, String degree, String departmentInput, int salary, String grantingInstitution) throws CollegeExceptions.NonDoctorChairmanException {
        boolean hasDepartment;
        String departmentName;
        if (departmentInput.equalsIgnoreCase("x")) {
            hasDepartment = false;
            departmentName = "no department";
        } else {
            hasDepartment = true;
            departmentName = departmentInput;
        }

        if (title == Title.PROFESSOR) {
            if (grantingInstitution == null || grantingInstitution.trim().isEmpty()) {
                throw new IllegalArgumentException("Granting institution is required for professors");
            }
            return new ProfessorLecturer(name, id, title, degree, hasDepartment, departmentName, salary, grantingInstitution);
        } else if (title == Title.DOCTOR) {
            return new DoctorLecturer(name, id, title, degree, hasDepartment, departmentName, salary);
        } else {
            return new Lecturer(name, id, title, degree, hasDepartment, departmentName, salary);
        }
    }

    public void addLecturerToCommittee(String lecturerName, String committeeName) throws CollegeExceptions.LecturerNotFoundException, 
            CollegeExceptions.CommitteeNotFoundException, CollegeExceptions.LecturerAlreadyInCommitteeException, CollegeExceptions.CommitteeDegreeMismatchException {
        Lecturer lecturer = getLecturerByName(lecturers, lecturerName);
        if (lecturer == null) {
            throw new CollegeExceptions.LecturerNotFoundException("Lecturer not found: " + lecturerName);
        }

        Committee committee = getCommitteeByName(committees, committeeName);
        if (committee == null) {
            throw new CollegeExceptions.CommitteeNotFoundException("Committee not found: " + committeeName);
        }

        if (committee.isMemberInCommittee(lecturer)) {
            throw new CollegeExceptions.LecturerAlreadyInCommitteeException("Lecturer is already a member of this committee");
        }

        committee.addMember(lecturer);
    }

    public void setCommitteeChairman(String committeeName, String chairmanName) throws CollegeExceptions.NonDoctorChairmanException, 
            CollegeExceptions.LecturerNotFoundException, CollegeExceptions.CommitteeNotFoundException {
        Lecturer newChairman = getLecturerByName(lecturers, chairmanName);
        if (newChairman == null) {
            throw new CollegeExceptions.LecturerNotFoundException("Lecturer not found: " + chairmanName);
        }

        if (!(newChairman instanceof DoctorLecturer)) {
            throw new CollegeExceptions.NonDoctorChairmanException("Chairman must be at least a Doctor");
        }

        Committee committee = getCommitteeByName(committees, committeeName);
        if (committee == null) {
            throw new CollegeExceptions.CommitteeNotFoundException("Committee not found: " + committeeName);
        }

        committee.setCommitteeHead(newChairman);
    }

    public Committee duplicateCommittee(String committeeName) throws CollegeExceptions.CommitteeNotFoundException, CollegeExceptions.NonDoctorChairmanException {
        Committee original = getCommitteeByName(committees, committeeName);
        if (original == null) {
            throw new CollegeExceptions.CommitteeNotFoundException("Committee not found: " + committeeName);
        }

        String newName = "new-" + original.getCommitteeName();
        Committee newCommittee = new Committee(newName, new ArrayList<>(original.getCommitteeMembers()), original.getCommitteeHead(), original.getMemberDegree());
        committees.add(newCommittee);
        return newCommittee;
    }

    public int compareArticleCount(String lecturer1Name, String lecturer2Name) throws CollegeExceptions.LecturerNotFoundException {
        Lecturer lec1 = getLecturerByName(lecturers, lecturer1Name);
        Lecturer lec2 = getLecturerByName(lecturers, lecturer2Name);

        if (lec1 == null) throw new CollegeExceptions.LecturerNotFoundException("First lecturer not found: " + lecturer1Name);
        if (lec2 == null) throw new CollegeExceptions.LecturerNotFoundException("Second lecturer not found: " + lecturer2Name);

        if (!(lec1 instanceof DoctorLecturer) || !(lec2 instanceof DoctorLecturer)) {
            throw new IllegalArgumentException("Both lecturers must be Doctor or Professor to compare articles");
        }

        return ((DoctorLecturer)lec1).getNumArticles() - ((DoctorLecturer)lec2).getNumArticles();
    }

    public int compareDepartmentsByStaff(String dept1Name, String dept2Name) throws CollegeExceptions.DepartmentNotFoundException {
        int count1 = 0, count2 = 0;
        boolean found1 = false, found2 = false;

        for (int i = 0; i < departments.size(); i++) {
            if (departments.get(i).getDepartment_Name().equals(dept1Name)) found1 = true;
            if (departments.get(i).getDepartment_Name().equals(dept2Name)) found2 = true;
        }

        if (!found1) throw new CollegeExceptions.DepartmentNotFoundException("Department not found: " + dept1Name);
        if (!found2) throw new CollegeExceptions.DepartmentNotFoundException("Department not found: " + dept2Name);

        for (int i = 0; i < lecturers.size(); i++) {
            if (lecturers.get(i).getLecturers_Department_Name().equals(dept1Name)) count1++;
            if (lecturers.get(i).getLecturers_Department_Name().equals(dept2Name)) count2++;
        }

        return count1 - count2;
    }

    public int compareDepartmentsByArticles(String dept1Name, String dept2Name) throws CollegeExceptions.DepartmentNotFoundException {
        int articles1 = 0, articles2 = 0;
        boolean found1 = false, found2 = false;

        for (int i = 0; i < departments.size(); i++) {
            if (departments.get(i).getDepartment_Name().equals(dept1Name)) found1 = true;
            if (departments.get(i).getDepartment_Name().equals(dept2Name)) found2 = true;
        }

        if (!found1) throw new CollegeExceptions.DepartmentNotFoundException("Department not found: " + dept1Name);
        if (!found2) throw new CollegeExceptions.DepartmentNotFoundException("Department not found: " + dept2Name);

        for (int i = 0; i < lecturers.size(); i++) {
            if (lecturers.get(i) instanceof DoctorLecturer) {
                DoctorLecturer dl = (DoctorLecturer)lecturers.get(i);
                if (dl.getLecturers_Department_Name().equals(dept1Name)) {
                    articles1 += dl.getNumArticles();
                }
                if (dl.getLecturers_Department_Name().equals(dept2Name)) {
                    articles2 += dl.getNumArticles();
                }
            }
        }

        return articles1 - articles2;
    }

    public boolean doesLecturerExistByName(ArrayList<Lecturer> lecturers, String name) {
        for (int i = 0; i < lecturers.size(); i++) {
            if (lecturers.get(i).getLecturerName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public boolean doesCommitteeExistByName(ArrayList<Committee> committees, String name) {
        for (int i = 0; i < committees.size(); i++) {
            if (committees.get(i).getCommitteeName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public boolean doesDepartmentExistByName(ArrayList<Department> departments, String name) {
        for (int i = 0; i < departments.size(); i++) {
            if (departments.get(i).getDepartment_Name().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public Lecturer getLecturerByName(ArrayList<Lecturer> lecturers, String name) {
        for (int i = 0; i < lecturers.size(); i++) {
            if (lecturers.get(i).getLecturerName().equalsIgnoreCase(name)) {
                return lecturers.get(i);
            }
        }
        return null;
    }

    public Committee getCommitteeByName(ArrayList<Committee> committees, String name) {
        for (int i = 0; i < committees.size(); i++) {
            if (committees.get(i).getCommitteeName().equalsIgnoreCase(name)) {
                return committees.get(i);
            }
        }
        return null;
    }

    public double calculateAverageSalaryByDepartment(String departmentName) {
        int totalSalary = 0;
        int count = 0;
        for (int i = 0; i < lecturers.size(); i++) {
            Lecturer lec = lecturers.get(i);
            if (lec.getLecturers_Department_Name().equalsIgnoreCase(departmentName)) {
                totalSalary += lec.getSalary();
                count++;
            }
        }
        if (count == 0) return -1;
        return (double) totalSalary / count;
    }

    public void printAllLecturers() {
        if (lecturers.size() == 0) {
            System.out.println("No lecturers available.");
            return;
        }
        for (int i = 0; i < lecturers.size(); i++) {
            System.out.println(lecturers.get(i).toString());
        }
    }

    public void printAllCommittees() {
        if (committees.size() == 0) {
            System.out.println("No committees available.");
            return;
        }
        for (int i = 0; i < committees.size(); i++) {
            Committee c = committees.get(i);
            System.out.println("Committee: " + c.getCommitteeName());
            System.out.println("  Chairman: " + c.getCommitteeHead().getLecturerName());
            System.out.println("  Members:");
            for (Lecturer member : c.getCommitteeMembers()) {
                System.out.println("    - " + member.getLecturerName());
            }
        }
    }

    public double calculateAverageCollegeSalary() {
        if (lecturers.size() == 0) return -1;
        int total = 0;
        for (int i = 0; i < lecturers.size(); i++) {
            total += lecturers.get(i).getSalary();
        }
        return (double) total / lecturers.size();
    }

    public void saveData(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        }
    }

    public static management loadData(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (management) ois.readObject();
        }
    }
}
