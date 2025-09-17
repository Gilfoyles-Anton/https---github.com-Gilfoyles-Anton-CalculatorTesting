public class App {
    public static void main(String[] args) {
        // Testing with Shape interface
        System.out.println("=== Testing with Shape Interface ===");
        Shape shape = new Circle(5);
        System.out.println("Circle Area: " + shape.area());
        System.out.println("Circle Perimeter: " + shape.perimeter());
        
        shape = new Rectangle(4, 6);
        System.out.println("Rectangle Area: " + shape.area());
        System.out.println("Rectangle Perimeter: " + shape.perimeter());
        
        System.out.println("\n=== Testing with AbstractShape ===");
        AbstractShape abstractShape = new Circle(5);
        System.out.println(abstractShape.getName());
        abstractShape.display();
        
        abstractShape = new Rectangle(4, 6);
        System.out.println(abstractShape.getName());
        abstractShape.display();
        
        System.out.println("\n=== Testing with Generic Box ===");
        Box<AbstractShape> shapeBox = new Box<>();
        shapeBox.setItem(new Circle(5));
        AbstractShape boxShape = shapeBox.getItem();
        System.out.println(boxShape.getName());
        boxShape.display();
        
        shapeBox.setItem(new Rectangle(4, 6));
        boxShape = shapeBox.getItem();
        System.out.println(boxShape.getName());
        boxShape.display();
        
        // Extra: Testing exception handling (using recommended solution)
        System.out.println("\n=== Testing Exception Handling ===");
        try {
            new Circle(-5); // Just create the object without storing it
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}