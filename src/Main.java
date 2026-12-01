import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search by Department");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Department Payroll Summary");
            System.out.println("7. Export Employees to CSV");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Department: ");
                    String dept = sc.nextLine().trim();
                    System.out.print("Salary: ");
                    try {
                        double sal = Double.parseDouble(sc.nextLine().trim());
                        dao.addEmployee(name, dept, sal);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary amount.");
                    }
                }
                case 2 -> dao.viewEmployees();
                case 3 -> {
                    System.out.print("Enter Department to search: ");
                    String dept = sc.nextLine().trim();
                    dao.searchByDepartment(dept);
                }
                case 4 -> {
                    try {
                        System.out.print("Employee ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New Salary: ");
                        double sal = Double.parseDouble(sc.nextLine().trim());
                        dao.updateSalary(id, sal);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID or salary.");
                    }
                }
                case 5 -> {
                    try {
                        System.out.print("Employee ID to delete: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        dao.deleteEmployee(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                }
            
                case 6 -> dao.viewDepartmentSummary();
                case 7 -> dao.exportToCSV("employees_report.csv");
                case 8 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Choose a valid option (1-8).");
            }
        }
    }
}