package Lab_04_Tasks;

public class Employee {
    int employeeID;
    String employeeName;
    double employeeSalary;

    Employee() {
        employeeID = 0;
        employeeName = "Unknown";
        employeeSalary = 0;
    }

    Employee(int ID, String name, double salary) {
        this.employeeID = ID;
        this.employeeName = name;
        this.employeeSalary = salary;
    }

    Employee(Employee other) {
        this.employeeID = other.employeeID;
        this.employeeName = other.employeeName;
        this.employeeSalary = other.employeeSalary;
    }

    void display() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Salary: " + employeeSalary);
    }

    public static void main(String[] args) {
        Employee employee1 = new Employee();
        employee1.display();
        Employee employee2 = new Employee(101, "Mustafa", 150000);
        Employee employee3 = new Employee(employee2);

        employee3.employeeName = "Moiz";
        employee3.employeeSalary = 90000;

        System.out.println("Original Employee:");
        employee2.display();
        System.out.println("Duplicate Employee:");
        employee3.display();
    }
}
