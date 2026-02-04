package bt6;

public abstract class Shape {

    public abstract double area();

    public void displayArea() {
        System.out.println("Diện tích: " + area());
    }
}
