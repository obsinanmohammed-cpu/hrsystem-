package hr;

import employees.Employee;
import java.util.ArrayList;

public class HRDepartment {

    // ARRAYLIST: stores all employees
    private ArrayList<Employee> employeeList = new ArrayList<>();

    public void hireEmployee(Employee e) {
        employeeList.add(e);
        System.out.println("✓ Hired: " + e.getName());
    }

    public void fireEmployee(int id) {
        Employee toRemove = null;
        for (Employee e : employeeList) {
            if (e.getId() == id) {
                toRemove = e;
                break;
            }
        }
        if (toRemove != null) {
            employeeList.remove(toRemove);
            System.out.println("✓ Fired: " + toRemove.getName());
        } else {
            System.out.println("No employee found with ID: " + id);
        }
    }

    // POLYMORPHISM: we call showInfo() on Employee type
    // but each type prints differently!
    public void showAllEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees in the system.");
            return;
        }
        System.out.println("\n===== All Employees =====");
        for (Employee e : employeeList) {
            e.showInfo();       // polymorphism here
            System.out.println("-------------------------");
        }
    }

    // POLYMORPHISM again: same loop, calculateSalary() is different per type
    public void showTotalPayroll() {
        double total = 0;
        for (Employee e : employeeList) {
            total += e.calculateSalary();
        }
        System.out.println("\nTotal Monthly Payroll: $" + total);
    }

    public int getTotalEmployees() { return employeeList.size(); }
}
