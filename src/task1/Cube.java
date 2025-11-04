package task1;

public final class Cube implements IShape {
    private final double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double CalculateArea() {
        return 6 * Math.pow(side, 2);
    }

    @Override
    public double CalculateVolume() {
        return Math.pow(side, 3);
    }
}
