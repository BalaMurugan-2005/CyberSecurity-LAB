import java.util.*;

public class InputValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String input = sc.nextLine();

        String name = input.trim();
        System.out.println("Name :" + name);
        name = name.replaceAll("[\\p{Cntrl}]", " ").trim();
        
        if (name.isEmpty()) {
            System.out.println("Invalid Input: Name is empty.");
        }
        else if (name.length() > 50) {
            System.out.println("Invalid Input: Name is too long.");
        }
        else if (!name.matches("[\\p{L} . '_\\-]+")) {
            System.out.println("Invalid Input: Use letters, spaces.");
        }
        else {
            System.out.println("Valid Name: " + name);
        }
        System.out.println("Name :" + name);

        sc.close();
    }
}

