/* Bianca Pereira
10/27/2025
lab10 exercise 9.1
This program creates a class rectangle that gets the area and perimeter of a rectangle and then outputs two different rectangles. */

public class RectangleAreaPerimeter {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle(4,40);
        System.out.println("The rectangle of width " + rectangle1.width + " and height " + rectangle1.height +
                " has an area of " + rectangle1.getArea() + " and a perimeter of " + rectangle1.getPerimeter());

        Rectangle rectangle2 = new Rectangle(3.5,35.9);
        System.out.println("The rectangle of width " + rectangle2.width + " and height " + rectangle2.height +
                " has an area of " + ((rectangle2.getArea() * 100) / 100) + " and a perimeter of " + rectangle2.getPerimeter());

    }
}
class Rectangle {
    double width;
    double height;

    Rectangle() {
        width = 1;
        height = 1;
    }
    Rectangle(double newWidth, double newHeight) {
        width = newWidth;
        height = newHeight;
    }
    double getArea() {
        return width * height;
    }
    double getPerimeter() {
        return 2 * (width + height);
    }
}
