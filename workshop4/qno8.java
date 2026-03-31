package workshop4;

import java.util.Scanner;

public class qno8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Enter 1 for Sign up");
            System.out.println("Enter 2 to Quit");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 2) {
                System.out.println("Thank you for using the application.");
                break;
            }

            if (choice == 1) {

                // FULL NAME
                System.out.print("Enter full name: ");
                String name = sc.nextLine();

                if (name.length() <= 4) {
                    System.out.println("Name must be more than 4 characters.");
                    continue;
                }

                // MOBILE NUMBER
                System.out.print("Enter mobile number: ");
                String mobile = sc.nextLine();

                if (mobile.length() != 10 || mobile.charAt(0) != '9') {
                    System.out.println("Invalid mobile number.");
                    continue;
                }

                // PASSWORD
                System.out.print("Enter password: ");
                String password = sc.nextLine();

                System.out.print("Confirm password: ");
                String confirm = sc.nextLine();

                if (!password.equals(confirm)) {
                    System.out.println("Password does not match.");
                    continue;
                }

                // DATE OF BIRTH
                System.out.print("Enter DOB (DD/MM/YYYY): ");
                String dob = sc.nextLine();

                String parts[] = dob.split("/");

                if (parts.length != 3) {
                    System.out.println("Invalid DOB format.");
                    continue;
                }

                int year = Integer.parseInt(parts[2]);
                int age = 2026 - year;

                if (age < 21) {
                    System.out.println("You must be at least 21 years old.");
                    continue;
                }

                System.out.println("Signup successful ✅");
            }
        }
    }
}