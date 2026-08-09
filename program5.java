// Program 5
class Geometry {

    void area(int side) {
        System.out.println("Area of Square = " + (side * side));
    }

    void area(int length, int width) {
        System.out.println("Area of Rectangle = " + (length * width));
    }

    void area(double radius) {
        System.out.println("Area of Circle = " + (3.14 * radius * radius));
    }

    public static void main(String[] args) {

        Geometry g = new Geometry();

        g.area(5);          // Square
        g.area(10, 5);      // Rectangle
        g.area(7.0);        // Circle
    }
}