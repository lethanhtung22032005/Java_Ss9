package bt5;

public class Main {
    public static void main(String[] args) {

        Employee[] list = new Employee[4];

        list[0] = new OfficeEmployee("An", 22, 300000);
        list[1] = new ProductionEmployee("Binh", 500, 15000);
        list[2] = new OfficeEmployee("Chi", 20, 320000);
        list[3] = new ProductionEmployee("Dung", 650, 14000);

        double total = 0;

        for (Employee e : list) {
            e.display();                     // gọi đúng theo kiểu thực tế
            total += e.calculateSalary();    // đa hình runtime
        }

        System.out.println("Tổng lương: " + total);
    }
}
