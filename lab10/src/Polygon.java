/* Bianca Pereira
10/29/2025
lab 10 exercise 9.9
Write a test program that creates three objects one for each constructor. For each object, display its perimeter and area. */

public class Polygon {
    public static void main(String[] args) {
        RegularPolygon polygon = new RegularPolygon();
        System.out.printf("The first area is %.4f and the perimeter is %.1f\n" , polygon.getArea() , polygon.getPerimeter());
        RegularPolygon polygon2 = new RegularPolygon(6,4);
        System.out.printf("The second area is %.4f and the perimeter is %.1f\n" , polygon2.getArea() , polygon2.getPerimeter());
        RegularPolygon polygon3 = new RegularPolygon(10, 4, 5.6,7.8);
        System.out.printf("The third area is %.4f and the perimeter is %.1f\n" , polygon3.getArea() , polygon3.getPerimeter());
    }
}
class RegularPolygon {
    private int n = 3;
    private double side = 1;
    private double x = 0;
    private double y = 0;
    RegularPolygon() {
    }
    RegularPolygon(int newN, double newSide){
        n = newN;
        side = newSide;
        x = 0;
        y = 0;
    }
    RegularPolygon(int newN, double newSide, double newX, double newY) {
        n = newN;
        side = newSide;
        x = newX;
        y= newY;
    }
    public double getSide() {
        return side;
    }
    public int getN() {
        return n;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    double getPerimeter(){
        return n * side;
    }
    double getArea(){
        return (n * Math.pow(side,2)) / (4 * Math.tan(Math.PI/n));
    }
}