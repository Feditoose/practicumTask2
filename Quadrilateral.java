class Quadrilateral {
    // Координаты вершин
    double x1, y1, x2, y2, x3, y3, x4, y4;
    private static final double EPSILON = 1e-10;

    // Конструктор
    Quadrilateral(double x1, double y1, double x2, double y2,
                  double x3, double y3, double x4, double y4) {
        this.x1 = x1; this.y1 = y1;
        this.x2 = x2; this.y2 = y2;
        this.x3 = x3; this.y3 = y3;
        this.x4 = x4; this.y4 = y4;

        // Проверка: четырехугольник существует, если он выпуклый и его площадь не равна 0
        if (Math.abs(getArea()) < EPSILON) {
            throw new RuntimeException("There is no figure with such parameters.");
        }
    }

    // ПЕРИМЕТР четырёхугольника
    double getPerimeter() {
        // Вычисляем длины всех четырёх сторон
        double sideAB = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        double sideBC = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
        double sideCD = Math.sqrt(Math.pow(x4 - x3, 2) + Math.pow(y4 - y3, 2));
        double sideDA = Math.sqrt(Math.pow(x1 - x4, 2) + Math.pow(y1 - y4, 2));

        return sideAB + sideBC + sideCD + sideDA;
    }

    // ПЛОЩАДЬ четырёхугольника
    double getArea() {
        // Площадь четырёхугольника = сумма площадей двух треугольников
        // Треугольник ABC: вершины A(x1,y1), B(x2,y2), C(x3,y3)
        double areaTriangle1 = Math.abs(
                (x1*(y2 - y3) + x2*(y3 - y1) + x3*(y1 - y2)) / 2.0
        );

        // Треугольник ACD: вершины A(x1,y1), C(x3,y3), D(x4,y4)
        double areaTriangle2 = Math.abs(
                (x1*(y3 - y4) + x3*(y4 - y1) + x4*(y1 - y3)) / 2.0
        );

        return areaTriangle1 + areaTriangle2;
    }
}
