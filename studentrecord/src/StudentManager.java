import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
        loadSampleData();
    }

    private void loadSampleData() {
        // Student 1
        Student s1 = new Student("S001", "Sok", "Chanrith", "chanrith.sok@gmail.com",
                "+855 12 345 678", "Computer Science", 3, 3.75);
        s1.setAddress("Street 371, Sangkat Boeung Keng Kang I");
        s1.setCity("Phnom Penh");
        s1.setZipCode("12000");
        s1.setEnrollmentDate("2023-09-01");

        // Payment history
        s1.addPaymentRecord(new PaymentRecord("P001", "2024-01-15", "Tuition Fee - Spring 2024",
                5000.00, 5000.00, "Paid", "Wing"));
        s1.addPaymentRecord(new PaymentRecord("P002", "2024-05-20", "Tuition Fee - Fall 2024",
                5000.00, 5000.00, "Paid", "ABA Transfer"));
        s1.addPaymentRecord(new PaymentRecord("P003", "2025-01-10", "Tuition Fee - Spring 2025",
                5000.00, 5000.00, "Pending", ""));

        // Study history
        s1.addStudyRecord(new StudyRecord("Jan 2023", "CS101", "Introduction to Programming", 3, "A", 4.0));
        s1.addStudyRecord(new StudyRecord("March 2023", "MATH201", "Calculus I", 4, "B+", 3.3));
        s1.addStudyRecord(new StudyRecord("July  2024", "CS201", "Data Structures", 3, "A-", 3.7));
        s1.addStudyRecord(new StudyRecord("Nov 2024", "CS202", "Algorithms", 3, "A", 4.0));
        students.add(s1);

        // Student 2
        Student s2 = new Student("S002", "Meas", "Sreypov", "sreypov.meas@outlook.com",
                "+855 92 678 901", "Business Administration", 2, 3.92);
        s2.setAddress("Street 2004, Sangkat Toul Kork");
        s2.setCity("Phnom Penh");
        s2.setZipCode("12100");
        s2.setEnrollmentDate("2024-01-15");

        s2.addPaymentRecord(new PaymentRecord("P004", "2024-01-20", "Tuition Fee - Spring 2024",
                4500.00, 4500.00, "Paid", "Cash"));
        s2.addPaymentRecord(new PaymentRecord("P005", "2024-05-15", "Tuition Fee - Fall 2024",
                4500.00, 4500.00, "Paid", "Pi Pay"));

        s2.addStudyRecord(new StudyRecord("Oct 2024", "BUS101", "Business Fundamentals", 3, "A", 4.0));
        s2.addStudyRecord(new StudyRecord("Jan 2024", "ECON101", "Microeconomics", 3, "A", 4.0));
        s2.addStudyRecord(new StudyRecord("May 2024", "BUS201", "Marketing Principles", 3, "A-", 3.7));
        students.add(s2);

        // Student 3
        Student s3 = new Student("S003", "Kim", "Sotheara", "sotheara.kim@yahoo.com",
                "+855 10 987 654", "Civil Engineering", 4, 3.68);
        s3.setAddress("Russian Federation Blvd, Sangkat Teuk Thla");
        s3.setCity("Phnom Penh");
        s3.setZipCode("12000");
        s3.setEnrollmentDate("2022-09-01");

        s3.addPaymentRecord(new PaymentRecord("P006", "2024-01-10", "Tuition Fee - Spring 2024",
                6000.00, 6000.00, "Paid", "ABA Transfer"));
        s3.addPaymentRecord(new PaymentRecord("P007", "2024-05-10", "Tuition Fee - Fall 2024",
                6000.00, 6000.00, "Paid", "Wing"));
        s3.addPaymentRecord(new PaymentRecord("P008", "2025-01-15", "Tuition Fee - Spring 2025",
                6000.00, 6000.00, "Overdue", ""));

        s3.addStudyRecord(new StudyRecord("Dec 2022", "ENG101", "Engineering Design", 4, "B+", 3.3));
        s3.addStudyRecord(new StudyRecord("Feb 2023", "ENG201", "Thermodynamics", 3, "B", 3.0));
        s3.addStudyRecord(new StudyRecord("July 2023", "ENG301", "Fluid Mechanics", 3, "A-", 3.7));
        students.add(s3);

        // Student 4
        Student s4 = new Student("S004", "Chhay", "Sophea", "sophea.chhay@gmail.com",
                "+855 96 123 4567", "Accounting", 1, 3.85);
        s4.setAddress("Street 315, Sangkat Boeung Salang");
        s4.setCity("Phnom Penh");
        s4.setZipCode("12102");
        s4.setEnrollmentDate("2024-09-01");

        s4.addPaymentRecord(new PaymentRecord("P009", "2024-09-05", "Tuition Fee - Fall 2024",
                4000.00, 4000.00, "Paid", "Credit Card"));
        s4.addPaymentRecord(new PaymentRecord("P010", "2025-01-05", "Tuition Fee - Spring 2025",
                4000.00, 4000.00, "Paid", "Wing"));

        s4.addStudyRecord(new StudyRecord("Jan 2024", "ACC101", "Principles of Accounting", 3, "A", 4.0));
        s4.addStudyRecord(new StudyRecord("June 2024", "ACC102", "Financial Accounting", 3, "A-", 3.7));
        students.add(s4);

        // Student 5
        Student s5 = new Student("S005", "Nguon", "Rathana", "rathana.nguon@icloud.com",
                "+855 17 456 789", "Information Technology", 3, 3.91);
        s5.setAddress("National Road 6, Sangkat Svay Dangkum");
        s5.setCity("Siem Reap");
        s5.setZipCode("17000");
        s5.setEnrollmentDate("2023-09-01");

        s5.addPaymentRecord(new PaymentRecord("P011", "2024-01-12", "Tuition Fee - Spring 2024",
                4800.00, 4800.00, "Paid", "ABA Transfer"));
        s5.addPaymentRecord(new PaymentRecord("P012", "2024-05-18", "Tuition Fee - Fall 2024",
                4800.00, 4800.00, "Paid", "Bank Transfer"));

        s5.addStudyRecord(new StudyRecord("Oct 2023", "IT301", "Database Systems", 3, "A", 4.0));
        s5.addStudyRecord(new StudyRecord("Feb 2024", "IT401", "Web Development", 3, "A", 4.0));
        s5.addStudyRecord(new StudyRecord("Nov 2024", "IT501", "Mobile App Development", 3, "A-", 3.7));
        students.add(s5);

        // Student 6
        Student s6 = new Student("S006", "Heng", "Dara", "dara.heng@gmail.com",
                "+855 12 789 012", "Mechanical Engineering", 2, 3.45);
        s6.setAddress("Street 598, Sangkat Boeung Keng Kang III");
        s6.setCity("Phnom Penh");
        s6.setZipCode("12000");
        s6.setEnrollmentDate("2024-01-15");

        s6.addPaymentRecord(new PaymentRecord("P013", "2024-01-20", "Tuition Fee - Spring 2024",
                5500.00, 5500.00, "Paid", "ABA Transfer"));
        s6.addPaymentRecord(new PaymentRecord("P014", "2024-05-25", "Tuition Fee - Fall 2024",
                5500.00, 5500.00, "Paid", "Wing"));

        s6.addStudyRecord(new StudyRecord("Feb 2024", "MECH101", "Engineering Mechanics", 3, "B", 3.0));
        s6.addStudyRecord(new StudyRecord("June 2024", "MECH201", "Materials Science", 3, "B+", 3.3));
        s6.addStudyRecord(new StudyRecord("Oct 2024", "MECH301", "Machine Design", 4, "A-", 3.7));
        students.add(s6);

        // Student 7
        Student s7 = new Student("S007", "Pov", "Chanmony", "chanmony.pov@yahoo.com",
                "+855 93 234 567", "Marketing", 3, 3.82);
        s7.setAddress("Street 63, Sangkat Boeung Keng Kang II");
        s7.setCity("Phnom Penh");
        s7.setZipCode("12000");
        s7.setEnrollmentDate("2023-09-01");

        s7.addPaymentRecord(new PaymentRecord("P015", "2024-01-08", "Tuition Fee - Spring 2024",
                4200.00, 4200.00, "Paid", "Pi Pay"));
        s7.addPaymentRecord(new PaymentRecord("P016", "2024-05-12", "Tuition Fee - Fall 2024",
                4200.00, 4200.00, "Paid", "Cash"));
        s7.addPaymentRecord(new PaymentRecord("P017", "2025-01-18", "Tuition Fee - Spring 2025",
                4200.00, 4200.00, "Pending", ""));

        s7.addStudyRecord(new StudyRecord("Sep 2023", "MKT101", "Principles of Marketing", 3, "A", 4.0));
        s7.addStudyRecord(new StudyRecord("Jan 2024", "MKT201", "Consumer Behavior", 3, "A-", 3.7));
        s7.addStudyRecord(new StudyRecord("May 2024", "MKT301", "Digital Marketing", 3, "B+", 3.3));
        students.add(s7);

        // Student 8
        Student s8 = new Student("S008", "Chea", "Bopha", "bopha.chea@outlook.com",
                "+855 89 456 123", "Law", 1, 3.95);
        s8.setAddress("Norodom Blvd, Sangkat Tonle Bassac");
        s8.setCity("Phnom Penh");
        s8.setZipCode("12000");
        s8.setEnrollmentDate("2024-09-01");

        s8.addPaymentRecord(new PaymentRecord("P018", "2024-09-10", "Tuition Fee - Fall 2024",
                5200.00, 5200.00, "Paid", "Wing"));
        s8.addPaymentRecord(new PaymentRecord("P019", "2025-01-12", "Tuition Fee - Spring 2025",
                5200.00, 5200.00, "Paid", "ABA Transfer"));

        s8.addStudyRecord(new StudyRecord("Sep 2024", "LAW101", "Introduction to Law", 3, "A", 4.0));
        s8.addStudyRecord(new StudyRecord("Nov 2024", "LAW102", "Constitutional Law", 3, "A", 4.0));
        students.add(s8);

        // Student 9
        Student s9 = new Student("S009", "Ly", "Vibol", "vibol.ly@icloud.com",
                "+855 70 678 345", "Electrical Engineering", 4, 3.58);
        s9.setAddress("Street 271, Sangkat Toul Tumpung I");
        s9.setCity("Phnom Penh");
        s9.setZipCode("12000");
        s9.setEnrollmentDate("2022-09-01");

        s9.addPaymentRecord(new PaymentRecord("P020", "2024-01-15", "Tuition Fee - Spring 2024",
                6500.00, 6500.00, "Paid", "Bank Transfer"));
        s9.addPaymentRecord(new PaymentRecord("P021", "2024-05-20", "Tuition Fee - Fall 2024",
                6500.00, 6500.00, "Paid", "Wing"));
        s9.addPaymentRecord(new PaymentRecord("P022", "2025-01-22", "Tuition Fee - Spring 2025",
                6500.00, 6500.00, "Overdue", ""));

        s9.addStudyRecord(new StudyRecord("Sep 2022", "EE101", "Circuit Analysis", 4, "B", 3.0));
        s9.addStudyRecord(new StudyRecord("Feb 2023", "EE201", "Electronics", 3, "B+", 3.3));
        s9.addStudyRecord(new StudyRecord("Sep 2023", "EE301", "Power Systems", 4, "A-", 3.7));
        s9.addStudyRecord(new StudyRecord("Feb 2024", "EE401", "Control Systems", 3, "A", 4.0));
        students.add(s9);

        // Student 10
        Student s10 = new Student("S010", "San", "Sreymom", "sreymom.san@gmail.com",
                "+855 15 890 234", "Architecture", 2, 3.78);
        s10.setAddress("Street 360, Sangkat Boeung Keng Kang I");
        s10.setCity("Phnom Penh");
        s10.setZipCode("12000");
        s10.setEnrollmentDate("2024-01-15");

        s10.addPaymentRecord(new PaymentRecord("P023", "2024-01-18", "Tuition Fee - Spring 2024",
                5800.00, 5800.00, "Paid", "Pi Pay"));
        s10.addPaymentRecord(new PaymentRecord("P024", "2024-05-22", "Tuition Fee - Fall 2024",
                5800.00, 5800.00, "Paid", "Wing"));

        s10.addStudyRecord(new StudyRecord("Jan 2024", "ARCH101", "Architectural Design I", 4, "A-", 3.7));
        s10.addStudyRecord(new StudyRecord("May 2024", "ARCH201", "Building Technology", 3, "A", 4.0));
        s10.addStudyRecord(new StudyRecord("Sep 2024", "ARCH301", "Urban Planning", 3, "B+", 3.3));
        students.add(s10);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void updateStudent(int index, Student student) {
        if (index >= 0 && index < students.size()) {
            students.set(index, student);
        }
    }

    public void deleteStudent(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
        }
    }

    public Student getStudent(int index) {
        if (index >= 0 && index < students.size()) {
            return students.get(index);
        }
        return null;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> searchStudents(String query) {
        String lowerQuery = query.toLowerCase();
        return students.stream()
                .filter(s -> s.getStudentId().toLowerCase().contains(lowerQuery) ||
                        s.getFirstName().toLowerCase().contains(lowerQuery) ||
                        s.getLastName().toLowerCase().contains(lowerQuery) ||
                        s.getEmail().toLowerCase().contains(lowerQuery) ||
                        s.getCourse().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public boolean isStudentIdExists(String studentId) {
        return students.stream()
                .anyMatch(s -> s.getStudentId().equalsIgnoreCase(studentId));
    }

    public int getStudentCount() {
        return students.size();
    }

    public double getAverageGPA() {
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }

    public long getActiveStudents() {
        return students.size();
    }

    public double getTotalRevenue() {
        return students.stream()
                .mapToDouble(Student::getTotalPayments)
                .sum();
    }
}