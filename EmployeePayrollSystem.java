import java.util.*;

class Employee {
    int id;
    String name;
    double basicSalary;
    double hra;
    double da;
    double grossSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        calculateSalary();
    }

    void calculateSalary() {
        hra = 0.2 * basicSalary; // 20% HRA
        da = 0.1 * basicSalary;  // 10% DA
        grossSalary = basicSalary + hra + da;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Basic Salary: " + basicSalary +
               " | HRA: " + hra + " | DA: " + da + " | Gross Salary: " + grossSalary;
    }
}

class PayrollSystem {
    private List<Employee> employees = new ArrayList<>();

    void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("Employee added successfully!");
    }

    void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
        } else {
            for (Employee e : employees) {
                System.out.println(e);
            }
        }
    }

    void searchEmployee(int id) {
        for (Employee e : employees) {
            if (e.id == id) {
                System.out.println("Employee Found:\n" + e);
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    void removeEmployee(int id) {
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Employee e = iterator.next();
            if (e.id == id) {
                iterator.remove();
                System.out.println("Employee removed successfully!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }
}

public class EmployeePayrollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PayrollSystem payroll = new PayrollSystem();
        int choice;

        do {
            System.out.println("\n====== EMPLOYEE PAYROLL SYSTEM ======");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Remove Employee");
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
                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();
                    payroll.addEmployee(new Employee(id, name, salary));
                    break;

                case 2:
                    payroll.displayEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();
                    payroll.searchEmployee(searchId);
                    break;

                case 4:
                    System.out.print("Enter Employee ID to remove: ");
                    int removeId = sc.nextInt();
                    payroll.removeEmployee(removeId);
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
