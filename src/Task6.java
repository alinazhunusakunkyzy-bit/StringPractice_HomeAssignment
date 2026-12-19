import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();

        StringBuilder sb = new StringBuilder();

        if (n < 1) {
            System.out.println("Invalid number.");
        } else {
            for (int i = 1; i <= n; i++) {
                sb.append(i);

                if (i < n) {
                    sb.append(", ");
                }
            }

            System.out.println("Result: " + sb);
        }

        input.close();
    }
}