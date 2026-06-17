public class ShapeDemo {

    public static void printAreas(
            Shape[] shapes) {

        for(Shape s : shapes) {
            System.out.println(
               s.getArea());
        }
    }

    public static Shape largest(
            Shape[] shapes) {

        Shape largest = shapes[0];

        for(Shape s : shapes) {
            if(s.getArea() >
               largest.getArea())
                largest = s;
        }

        return largest;
    }

    public static void main(String[] args) {

        try {

            Shape[] shapes = {
                new Circle(5),
                new Rectangle(4,6),
                new Triangle(3,4,5)
            };

            printAreas(shapes);

            System.out.println(
               "Largest = " +
               largest(shapes));

            Triangle t = new Triangle(1,2,10);

        } catch(InvalidShapeException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}