package task1;

public class Main {
    public static void main(String[] args) {
        IShape sphere = new Sphere(5);
        IShape cube = new Cube(5);
        IShape cylinder = new Cylinder(5, 10);
        IShape rectangle = new Rectangle(5, 10);

        System.out.println("Cube");
        System.out.println(cube.CalculateArea());
        System.out.println(cube.CalculateVolume());

        System.out.println("Rectangle");
        System.out.println(rectangle.CalculateArea());
        System.out.println(rectangle.CalculateVolume());

        System.out.println("Cylinder");
        System.out.println(cylinder.CalculateArea());
        System.out.println(cylinder.CalculateVolume());
    }
}