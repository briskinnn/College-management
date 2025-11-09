# College Staff Management System

## Authors
- Daniel Dzyuba
- Ron Briskin (216303917)

## Project Overview
This Java application manages college staff, departments, and committees with a focus on lecturers of different academic levels.

## Class Hierarchy
```
Lecturer (Base Class)
├── DoctorLecturer
└── ProfessorLecturer
```

### Lecturer Types
1. Regular Lecturer (FIRST_DEGREE, SECOND_DEGREE)
   - Basic lecturer information
   - Department assignment
   - Salary management

2. Doctor Lecturer (DOCTOR)
   - Everything from Regular Lecturer
   - Maintains list of published articles
   - Can be committee chairman

3. Professor Lecturer (PROFESSOR)
   - Everything from Doctor Lecturer
   - Stores granting institution
   - Can be committee chairman

## Features

### Staff Management
- Add new lecturers (all types)
- View all lecturers
- Calculate average salaries (college-wide and by department)
- Compare lecturers by number of articles

### Department Management
- Create new departments
- Assign lecturers to departments
- Compare departments by:
  - Number of staff
  - Total number of articles

### Committee Management
- Create committees
- Add/remove committee members
- Update committee chairman (must be Doctor or Professor)
- Duplicate committees
- View all committees

## Exception Handling
The system includes custom exceptions for various scenarios:
- NonDoctorChairmanException
- LecturerAlreadyInCommitteeException
- LecturerNotFoundException
- DepartmentNotFoundException
- CommitteeNotFoundException
- DuplicateNameException

## Usage Guide

### Adding a Lecturer
1. Choose option 1 from main menu
2. Enter lecturer details:
   - Name
   - ID
   - Title (select 1-4):
     1. FIRST_DEGREE
     2. SECOND_DEGREE
     3. DOCTOR
     4. PROFESSOR
   - Degree name
   - Department (or 'x' if none)
   - Salary
   - For Professors: granting institution
   - For Doctors/Professors: list of articles

### Managing Committees
1. Create committee (option 2)
2. Add members (option 3)
3. Update chairman if needed (option 4)
4. Remove members if needed (option 5)
5. Duplicate committee if needed (option 14)

### Department Operations
1. Create department (option 6)
2. View department statistics:
   - Average salary (option 8)
   - Compare staff counts (option 12)
   - Compare article counts (option 13)

## Test Suite
The project includes a comprehensive test suite (`CollegeSystemTests.java`) that verifies core functionality:

### Test Cases
1. **Lecturer Creation Test**
   - Verifies basic lecturer creation
   - Checks name and salary assignment

2. **Doctor Articles Test**
   - Tests article management for Doctor lecturers
   - Verifies article count and storage

3. **Professor Creation Test**
   - Validates professor creation with granting institution
   - Checks institution storage

4. **Committee Chairman Validation**
   - Ensures only Doctor/Professor can be chairman
   - Tests chairman validation exceptions

5. **Department Comparison Test**
   - Tests department staff count comparison
   - Verifies correct comparison results

6. **Committee Duplication Test**
   - Tests committee cloning functionality
   - Verifies naming convention ("new-" prefix)

7. **Exception Handling Test**
   - Tests professor creation without institution
   - Validates lecturer lookup behavior

### Running Tests
To run the test suite:
1. Compile all Java files
2. Run `java daniel_dzyuba_ron_briskin.CollegeSystemTests`
3. Check console output for test results (✓ for pass, ✗ for fail)

## Technical Notes
- Arrays resize automatically by doubling when full
- All classes implement toString() and equals()
- Exception handling throughout the system
- Input validation for all operations
- User-friendly menu interface 