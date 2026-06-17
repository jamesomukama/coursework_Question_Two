public class Triangle extends Shape {

    private double a,b,c;

    public Triangle(double a, double b, double c)
    throws InvalidShapeException {

        if(a+b<=c || a+c<=b || b+c<=a)
            throw new InvalidShapeException(
              "Triangle inequality violated");

        this.a=a;
        this.b=b;
        this.c=c;
    }

    @Override
    public double getArea() {

        double s=(a+b+c)/2;

        return Math.sqrt(
            s*(s-a)*(s-b)*(s-c));
    }

    @Override
    public double getPerimeter() {
        return a+b+c;
    }

    @Override
    public void resize(double factor) {
        a*=factor;
        b*=factor;
        c*=factor;
    }
}