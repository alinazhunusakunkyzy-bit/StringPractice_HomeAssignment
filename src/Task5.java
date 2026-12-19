import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter word: ");
        String word = input.nextLine();

        StringBuilder sb = new StringBuilder(word);

        sb.reverse();

        System.out.println("Reversed: " + sb);

        input.close();
    }
}