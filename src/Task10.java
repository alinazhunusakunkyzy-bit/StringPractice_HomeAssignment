import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];

        int sum = 0;

        for (int i = 0; i < 3; i++) {

            System.out.print("Enter name: ");
            names[i] = input.nextLine();

            System.out.print("Enter age: ");
            ages[i] = Integer.parseInt(input.nextLine());

            System.out.print("Enter grade: ");
            grades[i] = Integer.parseInt(input.nextLine());

            while (grades[i] < 0 || grades[i] > 100) {
                System.out.println("Invalid grade. Enter 0-100:");

                grades[i] = Integer.parseInt(input.nextLine());
            }

            sum += grades[i];
        }

        StringBuilder report = new StringBuilder();

        report.append("===== STUDENT REPORT =====\n");

        for (int i = 0; i < 3; i++) {
            report.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(grades[i])
                    .append("\n");
        }

        double average = sum / 3.0;

        report.append("\nAverage grade: ")
                .append(String.format("%.2f", average));

        System.out.println(report.toString());

        input.close();
    }
}