/* Bianca Pereira
11/05/2025
lab11 exercise 10.13
Write a test program that creates a MyRectangle2D object, displays its area and perimeter,
and displays the result of contains(3,3),contains(new MyRectangle2D(4,5,10.5,3.2)), and overlaps(new MyRectangle2D(3,5,2.3,5.4)). */

public class Rectangle {
    public static void main(String[] args) {
        MyRectangle2D r1 = new MyRectangle2D(2,2,5.5,4.9);
        System.out.printf("The rectangle area is %.2f and the rectangle perimeter is %.2f\n" , r1.getArea() , r1.getPerimeter());
        System.out.println("The point is in the rectangle: " + r1.contains(3,3));
        System.out.println("The rectangle is inside the original rectangle: " + r1.contains(new MyRectangle2D(4,5,10.5,3.2)));
        System.out.println("The rectangle overlaps the original rectangle: " + r1.overlaps(new MyRectangle2D(3,5,2.3,5.4)));
    }
}
class MyRectangle2D {
    private double x;
    private double y;
    private double width;
    private double height;

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
    public MyRectangle2D() {
        x = 0;
        y = 0;
        width = 1;
        height = 1;
    }
    public MyRectangle2D(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    public double getArea() {
        return width * height;
    }
    public double getPerimeter() {
        return 2 * (width + height);
    }
    public boolean contains(double x, double y) {
        return Math.abs(this.x - x) <= width / 2 && Math.abs(this.y - y) <= height / 2;
    }
    public boolean contains(MyRectangle2D r) {
        double side1 = x - width / 2;
        double side3 = x + width / 2;
        double side2 = y - height / 2;
        double side4 = y + height / 2;

        double thisSide1 = r.x - r.width / 2;
        double thisSide3 = r.x + r.width / 2;
        double thisSide2 = r.y - r.height / 2;
        double thisSide4 = r.y + r.height / 2;

        return thisSide1 >= side1 && thisSide2 <= side2 && thisSide3 >= side3 && thisSide4 <= side4;
    }
    public boolean overlaps(MyRectangle2D r) {
        return Math.abs(x - r.x) <= (width + r.width) / 2 && Math.abs(y - r.y) <= (height + r.height) / 2;
    }
}