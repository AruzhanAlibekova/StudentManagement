public class Student {
    private final String name;
    private final String studentId;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }
}