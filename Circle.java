import java.lang.Math;

public class Circle {
    double r;

    double getSquareOfCircle() {
        double square = Math.PI * Math.pow(r, 2);

        return square;
    }

    double getPerimeterOfCircl() {
        double perimeter = 2 * Math.PI * r;

        return perimeter;
    }

    Circle(double r) {
        this.r = r;
    }
}
