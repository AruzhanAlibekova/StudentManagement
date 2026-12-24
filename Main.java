public class Main {
    public static void main(String[] args) {
        Student student = new Student("S001", "Aruzhan");
        GradeService service = new GradeService();
        double[] grades = {90, 85, 95};
        double avg = service.average(grades);

        System.out.println("ID: " + student.getStudentId());
        System.out.println("Name: " + student.getName());
        System.out.println("Average: " + avg);
        System.out.println("Max: " + service.max(grades));
        System.out.println("GPA (4.0): " + service.calculateGPA(avg, 4.0));
        System.out.println("GPA (100): " + service.calculateGPA(avg, 100));
    }
}