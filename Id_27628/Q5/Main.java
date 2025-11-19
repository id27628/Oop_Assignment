package Id_27628.Q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27628";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== ATTENDANCE MANAGEMENT SYSTEM ===");
        
        try {
            // Create Institution
            Institution institution = createInstitution();
            
            // Create Department
            Department department = createDepartment();
            
            // Create Course
            Course course = createCourse();
            
            // Create Instructor
            Instructor instructor = createInstructor();
            
            // Create Student
            Student student = createStudent();
            
            // Create Class Session
            ClassSession classSession = createClassSession();
            
            // Create Attendance Record
            AttendanceRecord attendanceRecord = createAttendanceRecord();
            
            // Create Leave Request
            LeaveRequest leaveRequest = createLeaveRequest();
            
            // Create Attendance Summary
            AttendanceSummary attendanceSummary = createAttendanceSummary();
            
            // Generate attendance percentage
            double attendancePercentage = attendanceSummary.generateSummary();
            
            // Display final report
            displayFinalReport(institution, department, course, instructor, student, 
                             classSession, attendanceRecord, leaveRequest, 
                             attendanceSummary, attendancePercentage);
            
        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        }
    }

    private static Institution createInstitution() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Institution ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Institution Name: ");
        String institutionName = getStringInput();
        
        String code;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Institution Code (at least 3 characters): ");
            code = getStringInput();
            try {
                Institution temp = new Institution(id, institutionName, code, "TEMP");
                temp.setCode(code);
                break;
            } catch (AttendanceDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Institution Address: ");
        String address = getStringInput();
        
        return new Institution(id, institutionName, code, address);
    }

    private static Department createDepartment() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Department ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Department Name: ");
        String departmentName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Department Head: ");
        String departmentHead = getStringInput();
        
        return new Department(id, departmentName, departmentHead);
    }

    private static Course createCourse() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Course ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Course Name: ");
        String courseName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Course Code: ");
        String courseCode = getStringInput();
        
        int credits;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Credits: ");
            credits = getIntInput();
            try {
                Course temp = new Course(id, courseName, courseCode, credits);
                temp.setCredits(credits);
                break;
            } catch (AttendanceDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Course(id, courseName, courseCode, credits);
    }

    private static Instructor createInstructor() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Instructor ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Instructor Name: ");
        String instructorName = getStringInput();
        
        String email;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Email: ");
            email = getStringInput();
            try {
                Instructor temp = new Instructor(id, instructorName, email, "1234567890");
                temp.setEmail(email);
                break;
            } catch (AttendanceDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        String phone;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Phone (10 digits): ");
            phone = getStringInput();
            try {
                Instructor temp = new Instructor(id, instructorName, email, phone);
                temp.setPhone(phone);
                break;
            } catch (AttendanceDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Instructor(id, instructorName, email, phone);
    }

    private static Student createStudent() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Student ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Student Name: ");
        String studentName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Student ID: ");
        String studentID = getStringInput();
        
        int age;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Age: ");
            age = getIntInput();
            try {
                Student temp = new Student(id, studentName, studentID, age);
                temp.setAge(age);
                break;
            } catch (AttendanceDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Student(id, studentName, studentID, age);
    }

    private static ClassSession createClassSession() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Class Session ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Topic: ");
        String topic = getStringInput();
        
        return new ClassSession(id, LocalDate.now(), topic);
    }

    private static AttendanceRecord createAttendanceRecord() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Attendance Record ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Student ID: ");
        String studentID = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Session ID: ");
        int sessionID = getIntInput();
        
        String status;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Status (Present/Absent): ");
            status = getStringInput();
            try {
                AttendanceRecord temp = new AttendanceRecord(id, studentID, sessionID, status);
                temp.setStatus(status);
                break;
            } catch (AttendanceDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new AttendanceRecord(id, studentID, sessionID, status);
    }

    private static LeaveRequest createLeaveRequest() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Leave Request ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Reason: ");
        String reason = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Approved (true/false): ");
        boolean approved = getBooleanInput();
        
        return new LeaveRequest(id, LocalDate.now(), reason, approved);
    }

    private static AttendanceSummary createAttendanceSummary() throws AttendanceDataException {
        System.out.print(STUDENT_ID + " - Enter Attendance Summary ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Total Present: ");
        int totalPresent = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Total Absent: ");
        int totalAbsent = getIntInput();
        
        return new AttendanceSummary(id, totalPresent, totalAbsent);
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(STUDENT_ID + " - Error: Please enter a valid integer");
            }
        }
    }

    private static String getStringInput() {
        return scanner.nextLine().trim();
    }

    private static boolean getBooleanInput() {
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true") || input.equals("1") || input.equals("yes")) {
                return true;
            } else if (input.equals("false") || input.equals("0") || input.equals("no")) {
                return false;
            } else {
                System.out.println(STUDENT_ID + " - Error: Please enter true/false");
            }
        }
    }

    private static void displayFinalReport(Institution institution, Department department, 
                                         Course course, Instructor instructor, Student student, 
                                         ClassSession classSession, AttendanceRecord attendanceRecord, 
                                         LeaveRequest leaveRequest, AttendanceSummary attendanceSummary, 
                                         double attendancePercentage) {
        System.out.println(STUDENT_ID + " - === INPUT SUMMARY ===");
        System.out.println(STUDENT_ID + " - Institution ID: " + institution.getId());
        System.out.println(STUDENT_ID + " - Institution Name: " + institution.getInstitutionName());
        System.out.println(STUDENT_ID + " - Code: " + institution.getCode());
        System.out.println(STUDENT_ID + " - Address: " + institution.getAddress());
        
        System.out.println(STUDENT_ID + " - Department ID: " + department.getId());
        System.out.println(STUDENT_ID + " - Department Name: " + department.getDepartmentName());
        System.out.println(STUDENT_ID + " - Department Head: " + department.getDepartmentHead());
        
        System.out.println(STUDENT_ID + " - Course ID: " + course.getId());
        System.out.println(STUDENT_ID + " - Course Name: " + course.getCourseName());
        System.out.println(STUDENT_ID + " - Course Code: " + course.getCourseCode());
        System.out.println(STUDENT_ID + " - Credits: " + course.getCredits());
        
        System.out.println(STUDENT_ID + " - Instructor ID: " + instructor.getId());
        System.out.println(STUDENT_ID + " - Instructor Name: " + instructor.getInstructorName());
        System.out.println(STUDENT_ID + " - Email: " + instructor.getEmail());
        System.out.println(STUDENT_ID + " - Phone: " + instructor.getPhone());
        
        System.out.println(STUDENT_ID + " - Student ID: " + student.getId());
        System.out.println(STUDENT_ID + " - Student Name: " + student.getStudentName());
        System.out.println(STUDENT_ID + " - Student ID: " + student.getStudentID());
        System.out.println(STUDENT_ID + " - Age: " + student.getAge());
        
        System.out.println(STUDENT_ID + " - Class Session ID: " + classSession.getId());
        System.out.println(STUDENT_ID + " - Session Date: " + classSession.getSessionDate());
        System.out.println(STUDENT_ID + " - Topic: " + classSession.getTopic());
        
        System.out.println(STUDENT_ID + " - Attendance Record ID: " + attendanceRecord.getId());
        System.out.println(STUDENT_ID + " - Student ID: " + attendanceRecord.getStudentID());
        System.out.println(STUDENT_ID + " - Session ID: " + attendanceRecord.getSessionID());
        System.out.println(STUDENT_ID + " - Status: " + attendanceRecord.getStatus());
        
        System.out.println(STUDENT_ID + " - Leave Request ID: " + leaveRequest.getId());
        System.out.println(STUDENT_ID + " - Request Date: " + leaveRequest.getRequestDate());
        System.out.println(STUDENT_ID + " - Reason: " + leaveRequest.getReason());
        System.out.println(STUDENT_ID + " - Approved: " + leaveRequest.isApproved());
        
        System.out.println(STUDENT_ID + " - Attendance Summary ID: " + attendanceSummary.getId());
        System.out.println(STUDENT_ID + " - Report Date: " + attendanceSummary.getReportDate());
        System.out.println(STUDENT_ID + " - Total Present: " + attendanceSummary.getTotalPresent());
        System.out.println(STUDENT_ID + " - Total Absent: " + attendanceSummary.getTotalAbsent());
        System.out.println(STUDENT_ID + " - Attendance Percentage: " + attendancePercentage + "%");
        
        System.out.println(STUDENT_ID + " - =========================");
        System.out.println(STUDENT_ID + " - Institution created: " + institution.getInstitutionName() + " (" + institution.getCode() + ")");
        System.out.println(STUDENT_ID + " - Department created: " + department.getDepartmentName() + " - Head: " + department.getDepartmentHead());
        System.out.println(STUDENT_ID + " - Course created: " + course.getCourseName() + " (" + course.getCourseCode() + ") - Credits: " + course.getCredits());
        System.out.println(STUDENT_ID + " - Instructor created: " + instructor.getInstructorName() + " - Email: " + instructor.getEmail());
        System.out.println(STUDENT_ID + " - Student created: " + student.getStudentName() + " - Age: " + student.getAge());
        System.out.println(STUDENT_ID + " - Class Session created: " + classSession.getTopic() + " on " + classSession.getSessionDate());
        System.out.println(STUDENT_ID + " - Attendance Record created: " + attendanceRecord.getStudentID() + " - Status: " + attendanceRecord.getStatus());
        System.out.println(STUDENT_ID + " - Leave Request created: " + leaveRequest.getReason() + " - Approved: " + leaveRequest.isApproved());
        System.out.println(STUDENT_ID + " - Attendance Summary created - Percentage: " + attendancePercentage + "%");
    }
}