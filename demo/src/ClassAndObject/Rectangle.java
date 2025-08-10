package ClassAndObject;

public class Rectangle {
        int length, width;

        Rectangle(int l, int w) {
            length = l;
            width = w;
        }

        void printArea() {
            int area = length * width;
            System.out.println("Area: " + area);
        }

        void printPerimeter() {
            int perimeter = 2 * (length + width);
            System.out.println("Perimeter: " + perimeter);
        }
    }
