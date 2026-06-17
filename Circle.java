public class Circle extends Shape {

    private double radius;

    public Circle(double radius)
    throws InvalidShapeException {

        if(radius <= 0)
            throw new InvalidShapeException(
                "Invalid Radius");

        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) {

        if(factor <= 0)
            throw new IllegalArgumentException();

        radius *= factor;
    }
}