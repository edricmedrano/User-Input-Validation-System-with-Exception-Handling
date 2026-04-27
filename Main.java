import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> users = new ArrayList<String>();

        String name = "";
        int age = 0;
        String email = "";
        String phone = "";

    
        boolean done = false;
        while (done == false) {
            try {
                System.out.print("Enter name: ");
                name = UserInputValidator.checkName(input.nextLine());
                done = true;
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }

    
        done = false;
        while (done == false) {
            try {
                System.out.print("Enter age: ");
                age = UserInputValidator.checkAge(input.nextLine());
                done = true;
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }

    
        done = false;
        while (done == false) {
            try {
                System.out.print("Enter email: ");
                email = UserInputValidator.checkEmail(input.nextLine());
                done = true;
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }


        done = false;
        while (done == false) {
            try {
                System.out.print("Enter phone: ");
                phone = UserInputValidator.checkPhone(input.nextLine());
                done = true;
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }

        
        String user = name + " " + age + " " + email + " " + phone;
        users.add(user);

        System.out.println();
        System.out.println("User added successfully");
        System.out.println("List of users:");
        System.out.println(users);

        input.close();
    }
}
