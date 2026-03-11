public class Triangle implements Shapes {
    double height;
    double base;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public double getPerimeter() {
        // Hvis du ikke kender de andre sider, kan du returnere 0 eller beregne dem separat
        return 0;
    }
}