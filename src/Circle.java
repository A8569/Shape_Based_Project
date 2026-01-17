package jdbcShapeBasedProject;

import java.util.Scanner;

class Circle extends Shape {
    double radius;
    Scanner sc = new Scanner(System.in);

    public void area() {
        System.out.print("Enter radius: ");
        radius = sc.nextDouble();
        System.out.println("Area of Circle = " + (Math.PI * radius * radius));
    }

    public void perimeter() {
        System.out.println("Perimeter of Circle = " + (2 * Math.PI * radius));
    }
}