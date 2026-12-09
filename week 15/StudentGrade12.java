import java.util.Scanner;

public class StudentGrade12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner sc1 = new Scanner(System.in);

        String name, status;
        int totalStudent = 0;
        int studentsPass = 0;
        int studentsFail = 0;
        double quiz, midterm, finalExamScores, totalAssignment, finalScoreAssigment, finalGrade; 
        double[] assignment = new double[5];

        System.out.println("==== STUDENT GRADE INPUT ====");
        do {
            System.out.print("Input name student: ");
            name = sc1.nextLine();
            do {
               System.out.print("Input Quiz score: "); 
               quiz = sc.nextDouble();
               if (quiz < 0 || quiz > 100) {
                System.out.println("Invalid score! The score must be betweem 0-100.");
               }
            } while (quiz < 0 || quiz > 100);

            do {
                System.out.print("Input Midterm score: ");
                midterm = sc.nextDouble();
                if (midterm < 0 || midterm > 100) {
                    System.out.println("Invalid score! The score must be between 0-100.");
                }
            } while (midterm < 0 || midterm > 100);

            do {
                System.out.print("Input FInal Exam score: ");
                finalExamScores = sc.nextDouble();
                if (finalExamScores < 0 || finalExamScores > 100) {
                    System.out.println("Invalid score! The score must be between 0-100.");
                }
            } while (finalExamScores < 0 || finalExamScores > 100);

            totalAssignment = 0;
            for (int i = 0; i < assignment.length; i++) {
                System.out.print("Input score Assigment " + (i + 1) + " score: ");
                assignment[i] = sc.nextDouble();
                if (assignment[i] < 0 || assignment[i] > 100) {
                    System.out.println("Invalid score! Please input again.");
                    i--;
                    continue;
                }
                totalAssignment += assignment[i];
            }
            
            finalScoreAssigment = totalAssignment / assignment.length;

            finalGrade =calculateFinalGrade(quiz, midterm, finalExamScores, finalScoreAssigment);
            status = determineStatus(finalGrade);

            System.out.println("\n==== STUDENT GRADE RESULT ====");
            System.out.println("Student name: " + name);
            System.out.println("Final grade: " + finalGrade);
            System.out.println("Status: " + status);

            totalStudent++;

            if (status.equalsIgnoreCase("PASS")) {
                studentsPass++;
            }
            if (status.equalsIgnoreCase("FAIL")) {
                studentsFail++;
            }

            System.out.print("\nAdd another student? (y/n): ");
            name = sc1.nextLine();
        } while (name.equalsIgnoreCase("y"));

        System.out.println("\n ==== FINAL SUMMARY ====");
        System.out.println("Total Students: " + totalStudent);
        System.out.println("Passed Students: " + studentsPass);
        System.out.println("Failed Students: " + studentsFail);
        System.out.println("");
        sc.close();
        sc1.close();
    }

    public static double calculateFinalGrade(double quiz, double midterm, double finalExamScores, double finalScoreAssigment) {
        double finalGrade = (0.35 * quiz) + (0.15 * midterm) + (0.30 * finalExamScores) + (0.20 * finalScoreAssigment);
        return finalGrade;
    }

    public static String determineStatus(double finalGrade) {
        String status;
        if (finalGrade > 50) {
            status = "PASS";
        } else {
            status = "FAIL";
        }
        return status;
    }
}