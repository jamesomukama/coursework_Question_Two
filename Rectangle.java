public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height)
     throws InvalidShapeException {

        if(width <=0 || height <=0)
            throw new InvalidShapeException(
                "Invalid Rectangle");

        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2*(width + height);
    }

    @Override
    public void resize(double factor) {
        width *= factor;
        height *= factor;
    }
}