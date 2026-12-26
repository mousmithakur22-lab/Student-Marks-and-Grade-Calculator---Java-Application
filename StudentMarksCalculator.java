import java.util.Scanner;

public class StudentMarksCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Student Marks and Grade Calculator");
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            int subjects = readInt(scanner, "Enter number of subjects: ", 1, 100);
            int[] marks = readMarks(scanner, subjects);
            int total = calculateTotal(marks);
            double average = calculateAverage(total, subjects);

            System.out.println("\n--- Student Result ---");
            System.out.println("Name: " + name);
            System.out.println("Total marks: " + total + " / " + (subjects * 100));
            System.out.printf("Average / Percentage: %.2f%%%n", average);
            System.out.println("Grade: " + calculateGrade(average));
            System.out.println("Grade scale: A >= 90, B >= 80, C >= 70, D >= 60, E >= 50, F < 50");
        }
    }

    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                int value = Integer.parseInt(input.trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException exception) {
                // Invalid input is handled by the message below and another prompt.
            }
            System.out.println("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    public static int[] readMarks(Scanner scanner, int subjects) {
        int[] marks = new int[subjects];
        for (int i = 0; i < subjects; i++) {
            marks[i] = readInt(scanner, "Enter marks for subject " + (i + 1) + " (0-100): ", 0, 100);
        }
        return marks;
    }

    public static int calculateTotal(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public static double calculateAverage(int total, int subjects) {
        return (double) total / subjects;
    }

    public static char calculateGrade(double average) {
        if (average >= 90) return 'A';
        if (average >= 80) return 'B';
        if (average >= 70) return 'C';
        if (average >= 60) return 'D';
        if (average >= 50) return 'E';
        return 'F';
    }
}
