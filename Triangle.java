class Triangle {
    // Координаты вершин треугольника
    double x1, y1;
    double x2, y2;
    double x3, y3;
    private static final double EPSILON = 1e-10;

    // Конструктор
    Triangle(double x1, double y1,
             double x2, double y2,
             double x3, double y3) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;

        // Проверка: треугольник существует, если его площадь не равна 0
        if (Math.abs(getArea()) < EPSILON) {
            throw new RuntimeException("There is no figure with such parameters.");
        }
    }

    // Вспомогательный метод для вычисления расстояния между двумя точками
    private double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Метод для вычисления периметра треугольника
    public double getPerimeter() {
        // Вычисляем длины всех трех сторон
        double sideA = distance(x1, y1, x2, y2);
        double sideB = distance(x2, y2, x3, y3);
        double sideC = distance(x3, y3, x1, y1);

        return sideA + sideB + sideC;
    }

    // Метод для вычисления площади треугольника
    public double getArea() {
        // Используем формулу площади через координаты вершин
        return Math.abs((x1*(y2 - y3) + x2*(y3 - y1) + x3*(y1 - y2)) / 2.0);
    }

}
