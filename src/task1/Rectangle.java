package task1;

public final class Rectangle implements IShape {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double CalculateArea() {
        return length * width;
    }

    @Override
    public double CalculateVolume() {
        return 0.0;
    }
}