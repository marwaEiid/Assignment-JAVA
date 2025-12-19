package Assign;


import java.util.ArrayList;
import java.util.Scanner;

public class BusinessSystem{

    public static void main(String[] args) {



        ArrayList<Employee> employees = new ArrayList<>();

        // Adding initial employees
        employees.add(new Manager(1, "Ahmed", 10000, 3000));
        employees.add(new SalesPerson(2, "Mona", 7000, 2000));
        employees.add(new Intern(3, "Salma", 0));

        // Show initial employees
        System.out.println("=== Initial Employees ===");
        displayEmployees(employees);

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Employee Menu ===");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Total Payroll");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee(sc, employees);
                    break;

                case 2:
                    displayEmployees(employees);
                    break;

                case 3:
                    System.out.println("Total Payroll = " + calculateTotalPayroll(employees));
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    // ================= Helpers =================

    public static void displayEmployees(ArrayList<Employee> employees) {

        for (Employee emp : employees) {
            emp.displayInfo();
            System.out.println("Calculated Salary: " + emp.calculateSalary());

            // instanceof to check type
            if (emp instanceof Manager)
                System.out.println("Role: Manager");
            else if (emp instanceof SalesPerson)
                System.out.println("Role: Sales Person");
            else if (emp instanceof Intern)
                System.out.println("Role: Intern");

            System.out.println("-----------------------------");
        }

        System.out.println("Total Employees Created: " + Employee.employeeCount);
    }

    public static void addEmployee(Scanner sc, ArrayList<Employee> employees) {

        System.out.println("\nChoose Employee Type:");
        System.out.println("1. Manager");
        System.out.println("2. SalesPerson");
        System.out.println("3. Intern");
        System.out.print("Enter type: ");
        int type = sc.nextInt();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Base Salary: ");
        double base = sc.nextDouble();

        switch (type) {

            case 1:
                System.out.print("Enter Bonus: ");
                double bonus = sc.nextDouble();
                employees.add(new Manager(id, name, base, bonus));
                break;

            case 2:
                System.out.print("Enter Commission: ");
                double commission = sc.nextDouble();
                employees.add(new SalesPerson(id, name, base, commission));
                break;

            case 3:
                employees.add(new Intern(id, name, base));
                break;

            default:
                System.out.println("Invalid type!");
                return;
        }

        System.out.println("Employee Added Successfully!");
    }

    public static double calculateTotalPayroll(ArrayList<Employee> employees) {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        return total;


        }

}