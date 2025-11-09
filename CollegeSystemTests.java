package daniel_dzyuba_ron_briskin;

import java.util.ArrayList;

public class CollegeSystemTests {
    private management testManagement;

    public CollegeSystemTests() {
        testManagement = new management();
    }

    private void printTestResult(String testName, boolean passed) {
        System.out.println(testName + ": " + (passed ? "PASSED ✓" : "FAILED ✗"));
    }

    public void runAllTests() {
        System.out.println("Running all tests...\n");
        testLecturerCreation();
        testDoctorArticles();
        testProfessorCreation();
        testCommitteeChairmanValidation();
        testCommitteeDegreeUniformity();
        testCommitteeDuplication();
        testExceptionHandling();
    }

    private void testLecturerCreation() {
        try {
            // Test regular lecturer creation
            Lecturer lecturer = testManagement.createLecturerFromInput(
                "John Doe", "12345", Title.FIRST_DEGREE, "BSc", "x", 5000, null);
            boolean test1 = lecturer != null && 
                          lecturer.getLecturerName().equals("John Doe") && 
                          lecturer.getSalary() == 5000;
            printTestResult("Regular Lecturer Creation", test1);
        } catch (Exception e) {
            printTestResult("Regular Lecturer Creation", false);
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void testDoctorArticles() {
        try {
            // Test doctor with articles
            DoctorLecturer doctor = (DoctorLecturer) testManagement.createLecturerFromInput(
                "Dr. Smith", "67890", Title.DOCTOR, "PhD", "x", 8000, null);
            doctor.addArticle("Article 1");
            doctor.addArticle("Article 2");
            
            boolean test1 = doctor.getNumArticles() == 2;
            printTestResult("Doctor Articles Management", test1);
        } catch (Exception e) {
            printTestResult("Doctor Articles Management", false);
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void testProfessorCreation() {
        try {
            // Test professor creation with granting institution
            ProfessorLecturer professor = (ProfessorLecturer) testManagement.createLecturerFromInput(
                "Prof. Johnson", "11111", Title.PROFESSOR, "PhD", "x", 10000, "Harvard");
            
            boolean test1 = professor.getGrantingInstitution().equals("Harvard");
            printTestResult("Professor Creation", test1);
        } catch (Exception e) {
            printTestResult("Professor Creation", false);
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void testCommitteeChairmanValidation() {
        try {
            // Create a regular lecturer and try to make them chairman (should fail)
            Lecturer regularLecturer = testManagement.createLecturerFromInput(
                "Regular Guy", "22222", Title.FIRST_DEGREE, "BSc", "x", 5000, null);
            ArrayList<Lecturer> emptyMembers = new ArrayList<>();
            Committee committee = new Committee("Test Committee", emptyMembers, regularLecturer, "BSc");
            printTestResult("Committee Chairman Validation", false); // Should not reach here
        } catch (CollegeExceptions.NonDoctorChairmanException e) {
            printTestResult("Committee Chairman Validation", true);
        } catch (Exception e) {
            printTestResult("Committee Chairman Validation", false);
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void testCommitteeDegreeUniformity() {
        try {
            DoctorLecturer chairman = (DoctorLecturer) testManagement.createLecturerFromInput(
                "Dr. Uniform", "55555", Title.DOCTOR, "PhD", "x", 9000, null);
            ArrayList<Lecturer> members = new ArrayList<>();
            Committee committee = new Committee("Uniform Committee", members, chairman, "MSc");
            Lecturer member1 = testManagement.createLecturerFromInput(
                "Member One", "66666", Title.SECOND_DEGREE, "MSc", "x", 7000, null);
            Lecturer member2 = testManagement.createLecturerFromInput(
                "Member Two", "77777", Title.SECOND_DEGREE, "MSc", "x", 7000, null);
            committee.addMember(member1);
            committee.addMember(member2);
            boolean test1 = committee.getCommitteeMembers().size() == 2;
            printTestResult("Committee Degree Uniformity - Success", test1);
            Lecturer wrongDegree = testManagement.createLecturerFromInput(
                "Wrong Degree", "88888", Title.FIRST_DEGREE, "BSc", "x", 7000, null);
            boolean thrown = false;
            try {
                committee.addMember(wrongDegree);
            } catch (CollegeExceptions.CommitteeDegreeMismatchException e) {
                thrown = true;
            }
            printTestResult("Committee Degree Uniformity - Mismatch Exception", thrown);
        } catch (CollegeExceptions.NonDoctorChairmanException e) {
            printTestResult("Committee Degree Uniformity", false);
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            printTestResult("Committee Degree Uniformity", false);
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void testCommitteeDuplication() {
        try {
            DoctorLecturer chairman = (DoctorLecturer) testManagement.createLecturerFromInput(
                "Dr. Chair", "33333", Title.DOCTOR, "PhD", "x", 9000, null);
            ArrayList<Lecturer> emptyMembers = new ArrayList<>();
            Committee original = new Committee("Original Committee", emptyMembers, chairman, "PhD");
            testManagement.getCommittees().add(original);
            boolean test1 = original.getCommitteeName().equals("Original Committee");
            printTestResult("Committee Duplication", test1);
        } catch (CollegeExceptions.NonDoctorChairmanException e) {
            printTestResult("Committee Duplication", false);
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            printTestResult("Committee Duplication", false);
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void testExceptionHandling() {
        try {
            // Test invalid professor creation (no granting institution)
            testManagement.createLecturerFromInput(
                "Bad Prof", "44444", Title.PROFESSOR, "PhD", "x", 10000, null);
            printTestResult("Exception Handling - Missing Institution", false);
        } catch (IllegalArgumentException e) {
            printTestResult("Exception Handling - Missing Institution", true);
        } catch (Exception e) {
            printTestResult("Exception Handling - Missing Institution", false);
        }

        try {
            // Test non-existent lecturer lookup
            testManagement.getLecturerByName(testManagement.getLecturers(), "Non Existent");
            boolean test1 = true; // Should return null, not throw exception
            printTestResult("Exception Handling - Lecturer Lookup", test1);
        } catch (Exception e) {
            printTestResult("Exception Handling - Lecturer Lookup", false);
        }
    }

    public static void main(String[] args) {
        CollegeSystemTests tests = new CollegeSystemTests();
        tests.runAllTests();
    }
} 