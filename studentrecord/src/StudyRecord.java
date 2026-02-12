public class StudyRecord {
    private String semester;
    private String courseCode;
    private String courseName;
    private int credits;
    private String grade;
    private double gradePoint;

    public StudyRecord(String semester, String courseCode, String courseName, 
                      int credits, String grade, double gradePoint) {
        this.semester = semester;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.grade = grade;
        this.gradePoint = gradePoint;
    }

    // Getters
    public String getSemester() { return semester; }
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public int getCredits() { return credits; }
    public String getGrade() { return grade; }
    public double getGradePoint() { return gradePoint; }

    // Setters
    public void setGrade(String grade) { this.grade = grade; }
    public void setGradePoint(double gradePoint) { this.gradePoint = gradePoint; }
}
