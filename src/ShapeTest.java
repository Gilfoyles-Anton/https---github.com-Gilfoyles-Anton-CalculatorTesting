import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShapeTest {
    private AbstractShape circle;  // 改为 AbstractShape
    private AbstractShape rectangle;  // 改为 AbstractShape

    @BeforeEach
    public void setUp() {
        circle = new Circle(5); // radius 5
        rectangle = new Rectangle(4, 6); // width 4, height 6
    }

    @Test
    public void testCircleArea() {
        assertEquals(Math.PI * 25, circle.area(), 0.0001);
    }

    @Test
    public void testCirclePerimeter() {
        assertEquals(2 * Math.PI * 5, circle.perimeter(), 0.0001);
    }

    @Test
    public void testRectangleArea() {
        assertEquals(24, rectangle.area(), 0.0001);
    }

    @Test
    public void testRectanglePerimeter() {
        assertEquals(20, rectangle.perimeter(), 0.0001);
    }

    @Test
    public void testCircleName() {
        assertEquals("Circle", circle.getName());
    }

    @Test
    public void testRectangleName() {
        assertEquals("Rectangle", rectangle.getName());
    }
}
