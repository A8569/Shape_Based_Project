package jdbcShapeBasedProject;

import java.util.Scanner;

class Rectangle extends Shape {
    double length, breadth;
    Scanner sc = new Scanner(System.in);

    public void area() {
        System.out.print("Enter length: ");
        length = sc.nextDouble();
        System.out.print("Enter breadth: ");
        breadth = sc.nextDouble();
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    public void perimeter() {
        System.out.println("Perimeter of Rectangle = " + (2 * (length + breadth)));
    }
}