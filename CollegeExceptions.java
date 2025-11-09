package daniel_dzyuba_ron_briskin;

public class CollegeExceptions {
    public static class NonDoctorChairmanException extends Exception {
        public NonDoctorChairmanException(String message) {
            super(message);
        }
    }

    public static class LecturerAlreadyInCommitteeException extends Exception {
        public LecturerAlreadyInCommitteeException(String message) {
            super(message);
        }
    }

    public static class LecturerNotFoundException extends Exception {
        public LecturerNotFoundException(String message) {
            super(message);
        }
    }

    public static class DepartmentNotFoundException extends Exception {
        public DepartmentNotFoundException(String message) {
            super(message);
        }
    }

    public static class CommitteeNotFoundException extends Exception {
        public CommitteeNotFoundException(String message) {
            super(message);
        }
    }

    public static class DuplicateNameException extends Exception {
        public DuplicateNameException(String message) {
            super(message);
        }
    }

    public static class CommitteeDegreeMismatchException extends Exception {
        public CommitteeDegreeMismatchException(String message) {
            super(message);
        }
    }
} 