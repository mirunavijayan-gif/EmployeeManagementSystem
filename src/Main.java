import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n========== Employee Management System ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    employees.add(new Employee(id, name, department, salary));

                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:

                    if (employees.isEmpty()) {
                        System.out.println("No Employees Available.");
                    } else {

                        System.out.println("\nEmployee List");

                        for (Employee emp : employees) {
                            emp.display();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Employee emp : employees) {

                        if (emp.id == searchId) {

                            System.out.println("Employee Found");
                            emp.display();
                            found = true;
                            break;

                        }

                    }

                    if (!found) {
                        System.out.println("Employee Not Found");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < employees.size(); i++) {

                        if (employees.get(i).id == deleteId) {

                            employees.remove(i);
                            deleted = true;
                            System.out.println("Employee Deleted Successfully");
                            break;

                        }

                    }

                    if (!deleted) {

                        System.out.println("Employee Not Found");

                    }

                    break;

                case 5:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (choice != 5);
        System.out.println("Feature1 Branch Update");
        sc.close();

    }

}