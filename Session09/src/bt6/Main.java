package bt6;

public class Main {
    public static void main(String[] args) {

        Shape[] list = new Shape[3];
        list[0] = new Circle(2);
        list[1] = new Rectangle(3, 4);
        list[2] = new Rectangle(5); // dùng constructor overload (hình vuông)

        double total = 0;

        for (Shape s : list) {
            s.displayArea();     // override chạy theo object thật
            total += s.area();
        }

        System.out.println("Tổng diện tích: " + total);

        // ---- Test overloading ----
        Circle c = new Circle();
        System.out.println("Area overload method: " + c.area(10));
    }
}

