import java.util.Scanner;

public class GradeProcessor {

    // 1. Weighted average calculation
    public static double calculateWeightedAverage(int m1, int m2, int m3, double w1, double w2, double w3) {
        return (m1 * w1 + m2 * w2 + m3 * w3) / (w1 + w2 + w3);
    }

    // 2. Grade assignment using ONLY the ternary operator (no if or switch)
    public static char assignGrade(double average) {
        return (average >= 90.0) ? 'A'
             : (average >= 75.0) ? 'B'
             : (average >= 60.0) ? 'C'
             : 'F';
    }

    // Helper method with a visible side-effect to prove when short-circuiting skips evaluation
    public static boolean checkSubjectThreshold(String subjectLabel, int mark) {
        System.out.print(" [Evaluating " + subjectLabel + "(" + mark + ">=35)]");
        return mark >= 35;
    }

    // 3. Boolean pass check using && and ||
    // Passes if: average >= 40 AND at least two subjects are individually >= 35
    public static boolean checkPass(double average, int m1, int m2, int m3) {
        return (average >= 40.0) && (
            (checkSubjectThreshold("M1", m1) && checkSubjectThreshold("M2", m2)) ||
            (checkSubjectThreshold("M1", m1) && checkSubjectThreshold("M3", m3)) ||
            (checkSubjectThreshold("M2", m2) && checkSubjectThreshold("M3", m3))
        );
    }

    // Helper to process and display one student's complete report
    public static void processStudent(String name, int m1, int m2, int m3, double w1, double w2, double w3) {
        double avg = calculateWeightedAverage(m1, m2, m3, w1, w2, w3);
        char grade = assignGrade(avg);

        System.out.println("Student: " + name);
        System.out.printf("  Marks: [%d, %d, %d] | Weights: [%.1f, %.1f, %.1f]%n", m1, m2, m3, w1, w2, w3);
        System.out.printf("  Weighted Average: %.2f | Grade: %c%n", avg, grade);
        System.out.print("  Pass Evaluation Trace:");
        boolean passed = checkPass(avg, m1, m2, m3);
        System.out.println("\n  Result: " + (passed ? "PASS" : "FAIL"));
        System.out.println("------------------------------------------------------------");
    }

    public static void main(String[] args) {
        // Weights used across students (sum = 1.0)
        double w1 = 0.3, w2 = 0.3, w3 = 0.4;

        System.out.println("=== Student Grade & Pass Processor (4 Test Cases) ===\n");

        // Student 1: High scorer -> Grade A, short-circuits immediately after M1 & M2 pass
        processStudent("Student 1 (Top Scorer - Grade A)", 95, 92, 90, w1, w2, w3);

        // Student 2: Good scorer -> Grade B
        processStudent("Student 2 (Above Average - Grade B)", 78, 80, 72, w1, w2, w3);

        // Student 3: Borderline pass -> Grade F (< 60), yet PASSES overall (avg >= 40 & 2 subjects >= 35)
        processStudent("Student 3 (Borderline Pass - Grade F)", 38, 36, 55, w1, w2, w3);

        // Student 4 (Short-Circuit Edge Case 1):
        // High mark in M3 (95) pulls weighted average to 44.0 (>= 40),
        // but M1 (10) and M2 (10) fail -> fails the 2-subject rule.
        processStudent("Student 4 (Edge Case: Avg >= 40, but only 1 subject >= 35)", 10, 10, 95, w1, w2, w3);

        // Student 5 (Short-Circuit Edge Case 2):
        // Average is 26.0 (< 40). Because the left side of && is FALSE,
        // Java short-circuits and NEVER evaluates M1, M2, or M3 at all!
        processStudent("Student 5 (Short-Circuit Edge Case: Avg < 40)", 40, 40, 5, w1, w2, w3);

        // Optional interactive input section using Scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("Would you like to test custom input? (y/n): ");
        if (scanner.hasNext() && scanner.next().equalsIgnoreCase("y")) {
            System.out.print("Enter 3 marks (integers): ");
            int m1 = scanner.nextInt();
            int m2 = scanner.nextInt();
            int m3 = scanner.nextInt();

            System.out.print("Enter 3 weights (doubles): ");
            double cw1 = scanner.nextDouble();
            double cw2 = scanner.nextDouble();
            double cw3 = scanner.nextDouble();

            System.out.println();
            processStudent("Custom Student", m1, m2, m3, cw1, cw2, cw3);
        }
        scanner.close();
    }
}