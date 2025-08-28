import java.util.Scanner;
public class Exercise4
{
    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter password (minimum 8 characters): ");
        String password = scanner.nextLine ();
        // Validate the password length
        if (password.length () < 8)
        {
             System.out.println("The password should have at least 8 characters!");
        }
        else
        {
        System.out.println(" Registration Successful!");
        }

    }
}
