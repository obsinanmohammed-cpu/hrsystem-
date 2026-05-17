package employees;

// INHERITANCE
public class FullTimeEmployee extends Employee {

    private double baseSalary;
    private double bonusPercent; // e.g. 0.10 = 10% bonus

    // CONSTRUCTOR
    public FullTimeEmployee(String name, int id, String department,
            double baseSalary, double bonusPercent) {
        super(name, id, department); // calls Employee constructor
        this.baseSalary = baseSalary;
        this.bonusPercent = bonusPercent;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // METHOD OVERRIDING: full time gets base + bonus
    @Override
    public double calculateSalary() {
        return baseSalary + (baseSalary * bonusPercent);
    }

    @Override
    public void showInfo() {
        System.out.println("[Full-Time Employee]");
        super.showInfo();
        System.out.println("Base: $" + baseSalary + " | Bonus: " + (bonusPercent * 100) + "%");
    }
}
