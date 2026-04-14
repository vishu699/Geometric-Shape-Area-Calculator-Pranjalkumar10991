// Step 2: Implement Circle class from Shape contract [cite: 9, 29]
public class Circle implements Shape {
    private double radius; // Attribute for radius [cite: 31]

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        // Formula: π × radius² [cite: 33]
        return Math.PI * radius * radius;
    }
}