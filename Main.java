package daniel_dzyuba_ron_briskin;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;

// daniel dzyuba
// ron briskin 216303917

public class Main {

    public static Title parseTitleFromInput(int choice) {
        switch (choice) {
            case 1: return Title.FIRST_DEGREE;
            case 2: return Title.SECOND_DEGREE;
            case 3: return Title.DOCTOR;
            case 4: return Title.PROFESSOR;
            default: return null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        management management = null;
        final String DATA_FILE = "college_data.bin";
        File dataFile = new File(DATA_FILE);
        if (dataFile.exists()) {
            try {
                management = management.loadData(DATA_FILE);
                System.out.println("Loaded data from file.");
            } catch (Exception e) {
                System.out.println("Failed to load data. Starting with empty data.");
                management = new management();
            }
        } else {
            management = new management();
        }
        boolean running = true;

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1 - Add Lecturer to the college");
            System.out.println("2 - Add Committee to the college");
            System.out.println("3 - Add Lecturer to Committee");
            System.out.println("4 - Update Committee Chairman");
            System.out.println("5 - Remove Committee member");
            System.out.println("6 - Add Department");
            System.out.println("7 - Show average salary of all lecturers");
            System.out.println("8 - Show average salary by department");
            System.out.println("9 - Show all lecturers");
            System.out.println("10 - Show all committees");
            System.out.println("11 - Compare lecturers by articles");
            System.out.println("12 - Compare departments by staff count");
            System.out.println("13 - Compare departments by total articles");
            System.out.println("14 - Duplicate a committee");
            System.out.println("0 - Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // flush

            try {
                switch (choice) {
                    case 1:
                        String name;
                        while (true) {
                            System.out.print("Enter lecturer name: ");
                            name = sc.nextLine();
                            if (!management.doesLecturerExistByName(management.getLecturers(), name)) {
                                break;
                            }
                            System.out.println("A lecturer with this name already exists. Please enter a different name.");
                        }

                        System.out.print("Enter ID: ");
                        String id = sc.nextLine();

                        Title title = null;
                        while (title == null) {
                            System.out.println("Choose title:");
                            System.out.println("1 - FIRST_DEGREE");
                            System.out.println("2 - SECOND_DEGREE");
                            System.out.println("3 - DOCTOR");
                            System.out.println("4 - PROFESSOR");
                            int titleChoice = sc.nextInt();
                            sc.nextLine(); // flush
                            title = parseTitleFromInput(titleChoice);
                            if (title == null) {
                                System.out.println("Invalid choice. Try again.");
                            }
                        }

                        System.out.print("Enter degree name: ");
                        String degree = sc.nextLine();

                        String departmentInput;
                        while (true) {
                            System.out.print("Enter department name (or 'x' if doesn't exist): ");
                            departmentInput = sc.nextLine();

                            if (departmentInput.equalsIgnoreCase("x")) {
                                break;
                            }

                            if (management.doesDepartmentExistByName(management.getDepartments(), departmentInput)) {
                                break;
                            } else {
                                System.out.println("No department with this name exists. Try again.");
                            }
                        }

                        System.out.print("Enter salary: ");
                        int salary = sc.nextInt();
                        sc.nextLine();

                        String grantingInstitution = null;
                        if (title == Title.PROFESSOR) {
                            System.out.print("Enter granting institution: ");
                            grantingInstitution = sc.nextLine();
                        }

                        Lecturer newLecturer = management.createLecturerFromInput(name, id, title, degree, departmentInput, salary, grantingInstitution);
                        management.getLecturers().add(newLecturer);

                        if (title == Title.DOCTOR || title == Title.PROFESSOR) {
                            System.out.print("Enter number of articles: ");
                            int numArticles = sc.nextInt();
                            sc.nextLine();
                            DoctorLecturer docLecturer = (DoctorLecturer) newLecturer;
                            for (int i = 0; i < numArticles; i++) {
                                System.out.print("Enter article " + (i + 1) + " title: ");
                                String articleTitle = sc.nextLine();
                                docLecturer.addArticle(articleTitle);
                            }
                        }

                        System.out.println("Lecturer added successfully.");
                        break;

                    case 2:
                        String committeeName;
                        while (true) {
                            System.out.print("Enter committee name: ");
                            committeeName = sc.nextLine();
                            if (!management.doesCommitteeExistByName(management.getCommittees(), committeeName)) {
                                break;
                            }
                            System.out.println("A committee with this name already exists. Please enter a different name.");
                        }

                        System.out.print("Enter chairman name: ");
                        String chairName = sc.nextLine();
                        
                        try {
                            Lecturer chair = management.getLecturerByName(management.getLecturers(), chairName);
                            if (chair == null) {
                                System.out.println("No lecturer found with that name.");
                                break;
                            }

                            if (!(chair instanceof DoctorLecturer)) {
                                System.out.println("Chairman must be at least DOCTOR.");
                                break;
                            }

                            ArrayList<Lecturer> emptyMembers = new ArrayList<>();
                            System.out.print("Enter required degree for committee members (e.g., BA, MA, Dr, Prof): ");
                            String memberDegree = sc.nextLine();
                            Committee newCommittee = new Committee(committeeName, emptyMembers, chair, memberDegree);
                            management.getCommittees().add(newCommittee);
                            System.out.println("Committee added successfully.");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.println("Enter lecturer name: ");
                        String lecturerName = sc.nextLine();
                        System.out.println("Enter committee name: ");
                        String targetCommitteeName = sc.nextLine();
                        
                        try {
                            management.addLecturerToCommittee(lecturerName, targetCommitteeName);
                            System.out.println("Lecturer added to committee successfully.");
                        } catch (CollegeExceptions.CommitteeDegreeMismatchException e) {
                            System.out.println("Error: " + e.getMessage());
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.println("Enter committee name: ");
                        String committeeToUpdate = sc.nextLine();
                        System.out.println("Enter new chairman name: ");
                        String newChairName = sc.nextLine();
                        
                        try {
                            management.setCommitteeChairman(committeeToUpdate, newChairName);
                            System.out.println("Chairman updated successfully.");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 5:
                        System.out.println("Enter committee name: ");
                        String committeeNameToUpdate = sc.nextLine();
                        System.out.println("Enter lecturer name to remove: ");
                        String lecturerNameToRemove = sc.nextLine();
                        
                        Committee targetCommittee = management.getCommitteeByName(management.getCommittees(), committeeNameToUpdate);
                        if (targetCommittee == null) {
                            System.out.println("Committee not found.");
                            break;
                        }

                        Lecturer lecturerToRemove = management.getLecturerByName(management.getLecturers(), lecturerNameToRemove);
                        if (lecturerToRemove == null) {
                            System.out.println("Lecturer not found.");
                            break;
                        }

                        if (!targetCommittee.isMemberInCommittee(lecturerToRemove)) {
                            System.out.println("Lecturer is not a member of this committee.");
                            break;
                        }

                        targetCommittee.removeMember(lecturerToRemove);
                        System.out.println("Lecturer removed from committee.");
                        break;

                    case 6:
                        String departmentName;
                        while (true) {
                            System.out.print("Enter department name: ");
                            departmentName = sc.nextLine();
                            if (!management.doesDepartmentExistByName(management.getDepartments(), departmentName)) {
                                break;
                            }
                            System.out.println("A department with this name already exists. Try another.");
                        }

                        System.out.print("Enter number of students: ");
                        int numOfStudents = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter number of lecturers in this department: ");
                        int numLecturers = sc.nextInt();
                        sc.nextLine();

                        ArrayList<Lecturer> deptLecturers = new ArrayList<>();
                        for (int i = 0; i < numLecturers; i++) {
                            System.out.print("Enter lecturer name #" + (i + 1) + ": ");
                            String lecName = sc.nextLine();

                            Lecturer found = management.getLecturerByName(management.getLecturers(), lecName);
                            if (found == null) {
                                System.out.println("Lecturer not found. Try again.");
                                i--;
                                continue;
                            }
                            deptLecturers.add(found);
                            found.setLecturers_Department_Name(departmentName);
                        }

                        Department newDept = new Department(departmentName, numOfStudents, deptLecturers);
                        management.getDepartments().add(newDept);
                        System.out.println("Department added successfully.");
                        break;

                    case 7:
                        double collegeAvgSalary = management.calculateAverageCollegeSalary();
                        if (collegeAvgSalary == -1) {
                            System.out.println("No lecturers available to calculate average salary.");
                        } else {
                            System.out.println("Average salary of all lecturers in the college: " + collegeAvgSalary);
                        }
                        break;

                    case 8:
                        System.out.print("Enter department name: ");
                        String deptName = sc.nextLine();
                        double avgSalary = management.calculateAverageSalaryByDepartment(deptName);
                        if (avgSalary == -1) {
                            System.out.println("No lecturers found in this department.");
                        } else {
                            System.out.println("Average salary in department '" + deptName + "': " + avgSalary);
                        }
                        break;

                    case 9:
                        System.out.println("--- All Lecturers ---");
                        management.printAllLecturers();
                        break;

                    case 10:
                        System.out.println("--- All Committees ---");
                        management.printAllCommittees();
                        break;

                    case 11:
                        System.out.println("Enter first lecturer name: ");
                        String lecturer1 = sc.nextLine();
                        System.out.println("Enter second lecturer name: ");
                        String lecturer2 = sc.nextLine();
                        
                        try {
                            int comparison = management.compareArticleCount(lecturer1, lecturer2);
                            if (comparison > 0) {
                                System.out.println(lecturer1 + " has " + comparison + " more articles than " + lecturer2);
                            } else if (comparison < 0) {
                                System.out.println(lecturer2 + " has " + (-comparison) + " more articles than " + lecturer1);
                            } else {
                                System.out.println("Both lecturers have the same number of articles");
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 12:
                        System.out.println("Enter first department name: ");
                        String dept1 = sc.nextLine();
                        System.out.println("Enter second department name: ");
                        String dept2 = sc.nextLine();
                        
                        try {
                            int staffDiff = management.compareDepartmentsByStaff(dept1, dept2);
                            if (staffDiff > 0) {
                                System.out.println(dept1 + " has " + staffDiff + " more staff than " + dept2);
                            } else if (staffDiff < 0) {
                                System.out.println(dept2 + " has " + (-staffDiff) + " more staff than " + dept1);
                            } else {
                                System.out.println("Both departments have the same number of staff");
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 13:
                        System.out.println("Enter first department name: ");
                        String dept1Articles = sc.nextLine();
                        System.out.println("Enter second department name: ");
                        String dept2Articles = sc.nextLine();
                        
                        try {
                            int articlesDiff = management.compareDepartmentsByArticles(dept1Articles, dept2Articles);
                            if (articlesDiff > 0) {
                                System.out.println(dept1Articles + " has " + articlesDiff + " more articles than " + dept2Articles);
                            } else if (articlesDiff < 0) {
                                System.out.println(dept2Articles + " has " + (-articlesDiff) + " more articles than " + dept1Articles);
                            } else {
                                System.out.println("Both departments have the same number of articles");
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 14:
                        System.out.println("Enter committee name to duplicate: ");
                        String committeeToDuplicate = sc.nextLine();
                        
                        try {
                            Committee duplicated = management.duplicateCommittee(committeeToDuplicate);
                            System.out.println("Committee duplicated successfully as: " + duplicated.getCommitteeName());
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;

                    case 0:
                        try {
                            management.saveData(DATA_FILE);
                            System.out.println("Data saved. Exiting.");
                        } catch (IOException e) {
                            System.out.println("Failed to save data: " + e.getMessage());
                        }
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
}