package ClassAndObject;

public class Circle {

        double radius;

        Circle(double r) {
            radius = r;
        }

        void area() {
            double a = Math.PI * radius * radius;
            System.out.println("Area: " + a);
        }

        void circumference() {
            double c = 2 * Math.PI * radius;
            System.out.println("Circumference: " + c);
        }
    }


