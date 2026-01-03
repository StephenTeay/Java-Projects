package studentGradeManagement;

public class Student {
    private String studentId;
    private double[] grades;
    private String course;

    public String getStudentId() {
        return studentId;
    }

    public double[] getGrades() {
        return grades;
    }

    public String getCourse() {
        return course;
    }

    public Student(String studentId, String course, double[] grades) {
        this.studentId = studentId;
        this.course = course;
        this.grades = grades;
    }

    public double calculateAverage() {
        double sum = calculateTotal();
        return sum / grades.length;
    }

    public double calculateTotal() {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum;
    }

    public boolean isQualified() {
        double totalObtainable = grades.length * 100;
        double obtained = calculateTotal();
        return !(obtained < (0.7 * totalObtainable));
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Course: %-10s | Average: %.2f | Passed: %b",
                studentId, course, (int) calculateAverage(), isQualified());
    }
}

