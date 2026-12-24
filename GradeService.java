public class GradeService {
       
        public double average(double[] grades) {
        if (grades.length == 0) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.length;
    }
    
    public int count(double[] grades) {
        return grades.length;
    }

        public double max(double[] grades) {
        double max = 0;
        for (double g : grades) if (g > max) max = g;
        return max;
    }

        public double calculateGPA(double score) {
        return score / 100 * 4.0;
    }
}