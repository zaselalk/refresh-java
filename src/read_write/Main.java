package read_write;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int sessionCount = 5;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter user data");

        System.out.println("Enter username:");
        String username = sc.nextLine();
        System.out.println("Enter password:");
        String password = sc.nextLine();
        System.out.println("Enter age:");
        int age = sc.nextInt();
        System.out.println("Enter married:");
        boolean isMarried = false;
        try {
            isMarried = sc.nextBoolean();
        } catch (InputMismatchException e) {
            throw new Error("Invalid input");
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

        User user = new User(username, password, age, isMarried);
        System.out.println("Data you entered");
        System.out.println("Username:" + user.getUsername());
        System.out.println("Password:" + user.getPassword());
        System.out.println("Age:" + user.getAge());

    }
}
