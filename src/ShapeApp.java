class ShapeApp {

    static void main() {

        var shape = new Shape();
        System.out.println(shape.getCorner());

        Shape.Rectangle rectangle = shape.new Rectangle();

        System.out.println(rectangle.getCorner());
        System.out.println(rectangle.getParentCorner());

    }

}