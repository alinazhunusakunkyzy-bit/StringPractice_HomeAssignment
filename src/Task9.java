import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        StringBuilder sb = new StringBuilder("Hello");

        int choice;

        do {
            System.out.println("\n===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter text: ");
                    String appendText = input.nextLine();
                    sb.append(appendText);
                    break;

                case 2:
                    System.out.print("Enter position: ");
                    int position = Integer.parseInt(input.nextLine());

                    if (position >= 0 && position <= sb.length()) {
                        System.out.print("Enter text: ");
                        String insertText = input.nextLine();
                        sb.insert(position, insertText);
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;

                case 3:
                    System.out.print("Enter index: ");
                    int index = Integer.parseInt(input.nextLine());

                    if (index >= 0 && index < sb.length()) {
                        sb.deleteCharAt(index);
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;

                case 4:
                    sb.reverse();
                    break;

                case 5:
                    System.out.println("Current text: " + sb);
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        input.close();
    }
}