package employees;

// ABSTRACTION: you can't create just "an Employee", too vague
public abstract class Employee {

    // ENCAPSULATION: private, only accessible through getters/setters
    private String name;
    private int id;
    private String department;

    // CONSTRUCTOR
    public Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    // GETTERS AND SETTERS
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // ABSTRACTION: every employee type must calculate salary differently
    public abstract double calculateSalary();

    // Shared method
    public void showInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Dept: " + department);
        System.out.println("Monthly Salary: $" + calculateSalary());
    }
}
