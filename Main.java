import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("You see a note. Do you open it or ignore it?");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("ignore")) {
            System.out.println("You transformed into a zombie and died");
        } else if (choice.equalsIgnoreCase("open")) {
            System.out.println("The note is from your parents informing you of a zombie outbreak.");
        } else {
            System.out.println("Invalid choice.");
        }

        System.out.println("Suddenly you hear knocking at your door. Do you open the door or ignore it?");
        choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("ignore")) {
            System.out.println(
                    "You check the peephole and see another survivor getting bit. " +
                            "You are now alone, although safe."
            );
        } else if (choice.equalsIgnoreCase("open")) {
            System.out.println(
                    "You see another survivor who explains the cause of the outbreak and brings rations."
            );
        } else {
            System.out.println("Invalid choice.");
        }

        System.out.println("You are bored. Do you turn on the TV? (yes/no)");
        choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("no")) {
            System.out.println("You fall asleep.");
        } else if (choice.equalsIgnoreCase("yes")) {
            System.out.println("You see that the zombies are multiplying fast and you must leave.");
        } else {
            System.out.println("Invalid choice.");
        }
        System.out.println("While you were leaving, you come across a vile labelled 'cure,' do you use it on a zombie? (yes/no)");
                choice= scanner.nextLine();
                if (choice.equalsIgnoreCase("no")) {
                    System.out.println("You manage to escape, but live in constant fear of the outbreak.");
                } else if (choice.equalsIgnoreCase("yes")) {
                    System.out.println("You cured the outbreak!");
                } else {
                    System.out.println("Invalid choice");
                    scanner.close();
                }


    }
}


