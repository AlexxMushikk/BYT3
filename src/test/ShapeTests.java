package test;

import task1.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShapeTests {
    private final IShape sphere = new Sphere(5);
    private final IShape cube = new Cube(5);
    private final IShape cylinder = new Cylinder(5, 10);
    private final IShape rectangle = new Rectangle(5, 10);

    // Sphere
    @Test
    void testSphereCalculateArea() {
        assertEquals(314.159, sphere.CalculateArea(), 0.001);
    }

    @Test
    void testSphereCalculateVolume() {
        assertEquals(523.598, sphere.CalculateVolume(), 0.001);
    }
    // Cube
    @Test
    void testCubeCalculateArea() {
        assertEquals(150, cube.CalculateArea(), 0.001);
    }

    @Test
    void testCubeCalculateVolume() {
        assertEquals(125, cube.CalculateVolume(), 0.001);
    }
    // Rectangle
    @Test
    void testCylinderCalculateArea() {
        assertEquals(50, rectangle.CalculateArea(), 0.001);
    }

    @Test
    void testCylinderCalculateVolume() {
        assertEquals(0, rectangle.CalculateVolume(), 0.001);
    }
    // Cylinder
    @Test
    void testRectangleCalculateArea() {
        assertEquals(471.238, cylinder.CalculateArea(), 0.001);
    }

    @Test
    void testRectangleCalculateVolume() {
        assertEquals(785.398, cylinder.CalculateVolume(), 0.001);
    }
}
