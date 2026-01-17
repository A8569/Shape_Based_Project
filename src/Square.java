package jdbcShapeBasedProject;

import java.util.Scanner;

class Square extends Shape {
    double side;
    Scanner sc = new Scanner(System.in);

    public void area() {
        System.out.print("Enter side: ");
        side = sc.nextDouble();
        System.out.println("Area of Square = " + (side * side));
    }

    public void perimeter() {
        System.out.println("Perimeter of Square = " + (4 * side));
    }
}

