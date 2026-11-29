/*Nzinrit shalom Ezekiel
CIS/CSC/24/053
COMPUTER SCIENCE*/
/*
 * Laboratory 4
 * Task 4.6: Login Authentication
 * Description: This program checks a username
 * and password entered by the user against stored
 * credentials using the equals() method.
 * It displays either Access granted or Access denied.
 */
import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String username = "Shalom";
        String password = "12345";

        System.out.print("Enter username: ");
        String enteredUsername = input.nextLine();

        System.out.print("Enter password: ");
        String enteredPassword = input.nextLine();

        if (enteredUsername.equals(username) &&
            enteredPassword.equals(password)) {

            System.out.println("Access granted");

        } else {
            System.out.println("Access denied");
        }

        input.close();
    }
}