// Step 3: Implement Square class from Shape contract [cite: 9, 35]
public class Square implements Shape {
    private double side; // Attribute for side [cite: 37]

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() {
        // Formula: side × side [cite: 39]
        return side * side;
    }
}