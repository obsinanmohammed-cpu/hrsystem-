package employees;

// INHERITANCE
public class Intern extends Employee {

    private int hoursWorked;
    private double hourlyRate;

    // CONSTRUCTOR
    public Intern(String name, int id, String department,
            int hoursWorked, double hourlyRate) {
        super(name, id, department);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // METHOD OVERRIDING: intern gets paid by hour, no bonus
    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public void showInfo() {
        System.out.println("[Intern]");
        super.showInfo();
        System.out.println("Hours: " + hoursWorked + " | Rate: $" + hourlyRate + "/hr");
    }
}
