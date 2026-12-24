public class GradeService {
    // average

    public int count(double[] grades) {
        return grades.length;
    }

        public double max(double[] grades) {
        double max = 0;
        for (double g : grades) if (g > max) max = g;
        return max;
    }

    // gpa
}