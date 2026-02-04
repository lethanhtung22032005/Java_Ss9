package bt5;

public class OfficeEmployee extends Employee {
    private int workingDays;
    private double salaryPerDay;

    public OfficeEmployee(String name, int workingDays, double salaryPerDay) {
        super(name);
        this.workingDays = workingDays;
        this.salaryPerDay = salaryPerDay;
    }

    @Override
    public double calculateSalary() {
        return workingDays * salaryPerDay;
    }
}
