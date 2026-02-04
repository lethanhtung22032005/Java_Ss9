package bt1;

public class Student extends Person {
    private String studentId;
    private double gpa;

    public Student() {
    }

    public Student(String fullName, int age, String studentId, double gpa) {
        super(fullName, age);
        this.studentId = studentId;
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4) {
            this.gpa = gpa;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mã SV: " + studentId);
        System.out.println("Điểm TB: " + gpa);
    }
}
