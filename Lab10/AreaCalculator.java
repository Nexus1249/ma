package Lab10;
import java.util.Scanner;

public class AreaCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the side of square: ");
        int side = scanner.nextInt();
        System.out.println("Area of square: " + calculateArea(side));
        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();
        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.nextDouble();
        System.out.println("Area of rectangle: " + calculateArea(length, width));
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();
        System.out.printf("Area of circle:", calculateArea(radius));
        scanner.close();
    }
    public static int calculateArea(int side) {
        return side * side;
    }
    public static double calculateArea(double length, double width) {
        return length * width;
    }
    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
}