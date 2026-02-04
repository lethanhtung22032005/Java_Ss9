package bt6;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // 🔹 Overloading constructor (hình vuông)
    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    @Override
    public double area() {
        return width * height;
    }
}
