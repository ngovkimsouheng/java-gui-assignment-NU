import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String course;
    private int year;
    private double gpa;
    
    // New fields
    private String address;
    private String city;
    private String zipCode;
    private List<PaymentRecord> paymentHistory;
    private List<StudyRecord> studyHistory;
    private String profileImagePath;
    private String enrollmentDate;

    public Student(String studentId, String firstName, String lastName, 
                   String email, String phone, String course, int year, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.year = year;
        this.gpa = gpa;
        this.address = "";
        this.city = "";
        this.zipCode = "";
        this.paymentHistory = new ArrayList<>();
        this.studyHistory = new ArrayList<>();
        this.profileImagePath = "";
        this.enrollmentDate = "";
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCourse() { return course; }
    public int getYear() { return year; }
    public double getGpa() { return gpa; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getZipCode() { return zipCode; }
    public List<PaymentRecord> getPaymentHistory() { return paymentHistory; }
    public List<StudyRecord> getStudyHistory() { return studyHistory; }
    public String getProfileImagePath() { return profileImagePath; }
    public String getEnrollmentDate() { return enrollmentDate; }

    // Setters
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCourse(String course) { this.course = course; }
    public void setYear(int year) { this.year = year; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public void setProfileImagePath(String profileImagePath) { this.profileImagePath = profileImagePath; }
    public void setEnrollmentDate(String enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public String getFullAddress() {
        if (address.isEmpty()) return "N/A";
        return address + ", " + city + " " + zipCode;
    }
    
    public void addPaymentRecord(PaymentRecord payment) {
        paymentHistory.add(payment);
    }
    
    public void addStudyRecord(StudyRecord study) {
        studyHistory.add(study);
    }
    
    public double getTotalPayments() {
        return paymentHistory.stream()
                .mapToDouble(PaymentRecord::getAmount)
                .sum();
    }
    
    public double getOutstandingBalance() {
        double total = paymentHistory.stream()
                .mapToDouble(PaymentRecord::getTotalAmount)
                .sum();
        double paid = paymentHistory.stream()
                .filter(p -> p.getStatus().equals("Paid"))
                .mapToDouble(PaymentRecord::getAmount)
                .sum();
        return total - paid;
    }

    @Override
    public String toString() {
        return String.format("%s - %s %s", studentId, firstName, lastName);
    }
}
