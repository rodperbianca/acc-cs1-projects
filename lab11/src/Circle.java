/* Bianca Pereira
11/03/2025
lab 11 exercise 10.11
Write a test program that creates a Circle2D object, displays its area and perimeter,
and displays the result of contains(3,3),contains(new Circle2D(4,5,10.5)), and overlaps(new Circle2D(3,5,2.3)). */

public class Circle {
    public static void main(String[] args) {
        Circle2D c1 = new Circle2D(2,2,2.5);
        System.out.printf("The circle area is %.2f and the circle perimeter is %.2f\n" , c1.getArea() , c1.getPerimeter());
        System.out.println("The point is in the circle: " + c1.contains(3,3));
        System.out.println("The circle is inside the original circle: " + c1.contains(new Circle2D(4,5,10.5)));
        System.out.println("The circle overlaps the original circle: " + c1.overlaps(new Circle2D(3,5,2.3)));
    }
}

class Circle2D {
        // double data fields for x,y and radius and their getter methods.
    private double x;
    private double y;
    private double radius;

    public double getRadius() {
        return radius;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
        // no-arg constructor
    public Circle2D() {
        x = 0;
        y = 0;
        radius = 1;
    }
        //constructor with a specified x,y and radius

    public Circle2D(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }
        // method that calculate the area
    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }
        // method that calculate the perimeter
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    // method that see if the x,y coordinates are inside the original circle
    public boolean contains(double x, double y) {
        return Math.pow(getX() - x,2) + Math.pow(getY() - y,2) < Math.pow(radius, 2);
    }
    // method that see if a circle is inside the original circle
    public boolean contains(Circle2D circle) {
        if (circle.radius > this.radius) return false;
        return Math.pow(circle.x - this.x,2) + Math.pow(circle.y - this.y,2) < Math.pow(this.radius - circle.radius, 2);
    }
    // method that see if a circle overlaps the original circle
    public boolean overlaps(Circle2D circle) {
        double distanceSquared = Math.pow(circle.x - this.x, 2) + Math.pow(circle.y - this.y, 2);
        double radiusDiffSquared = Math.pow(this.radius - circle.radius, 2);
        double radiusSumSquared = Math.pow(this.radius + circle.radius, 2);
        return distanceSquared < radiusSumSquared && distanceSquared > radiusDiffSquared;
    }
}