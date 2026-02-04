package bt5;

public class ProductionEmployee extends Employee {
    private int quantity;
    private double payPerProduct;

    public ProductionEmployee(String name, int quantity, double payPerProduct) {
        super(name);
        this.quantity = quantity;
        this.payPerProduct = payPerProduct;
    }

    @Override
    public double calculateSalary() {
        return quantity * payPerProduct;
    }
}
