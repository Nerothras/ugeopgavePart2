public class Rectangle implements Shapes {
    double height;
    double width;

    Rectangle(double h, double w) {
        this.height = h;
        this.width = w;
    }

    @Override
    public double getArea() {
        return height * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (height + width);
    }
}
