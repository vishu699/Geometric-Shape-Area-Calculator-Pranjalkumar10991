public class Main {
    public static void main(String[] args) {
        // Use Shape with a capital 'S'
        Circle s1 = new Circle(5); 
        Shape s2 = new Square(4); 

        System.out.printf("Area of Circle: %.1f%n", s1.calculateArea()); 
        System.out.printf("Area of Square: %.1f%n", s2.calculateArea()); 
    }
}