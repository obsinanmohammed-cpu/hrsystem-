
import employees.FullTimeEmployee;
import employees.Intern;
import hr.HRDepartment;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        HRDepartment hr = new HRDepartment();
        Scanner scanner = new Scanner(System.in);

        // Pre-load some employees
        hr.hireEmployee(new FullTimeEmployee("Yani Akram", 101, "Engineering", 3000, 10.0));
        hr.hireEmployee(new Intern("Umar jafar", 201, "Marketing", 800, 5.0));

        boolean running = true;

        while (running) {
            System.out.println("\n==== HR System Menu ====");
            System.out.println("1. Show all employees");
            System.out.println("2. Hire Full-Time Employee");
            System.out.println("3. Hire Intern");
            System.out.println("4. Fire Employee by ID");
            System.out.println("5. Show total payroll");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            // EXCEPTION HANDLING: user might type a letter instead of number
            try {
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice == 1) {
                    hr.showAllEmployees();

                } else if (choice == 2) {
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Department: ");
                    String dept = scanner.nextLine();
                    System.out.print("Base Salary: ");
                    double salary = Double.parseDouble(scanner.nextLine());
                    System.out.print("Bonus % (e.g. 0.10 for 10%): ");
                    double bonus = Double.parseDouble(scanner.nextLine());
                    hr.hireEmployee(new FullTimeEmployee(name, id, dept, salary, bonus));

                } else if (choice == 3) {
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Department: ");
                    String dept = scanner.nextLine();
                    System.out.print("Hours Worked: ");
                    int hours = Integer.parseInt(scanner.nextLine());
                    System.out.print("Hourly Rate: ");
                    double rate = Double.parseDouble(scanner.nextLine());
                    hr.hireEmployee(new Intern(name, id, dept, hours, rate));

                } else if (choice == 4) {
                    System.out.print("Enter Employee ID to fire: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    hr.fireEmployee(id);

                } else if (choice == 5) {
                    hr.showTotalPayroll();

                } else if (choice == 6) {
                    System.out.println("Goodbye!");
                    running = false;

                } else {
                    System.out.println("Please choose 1 to 6.");
                }

            } catch (NumberFormatException e) {
                // Runs when user types text where number is expected
                System.out.println("Invalid input! Please enter a number. Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
