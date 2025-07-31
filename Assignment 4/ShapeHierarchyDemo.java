class Shape {
    void display() {
        System.out.println("This is a shape");
    }
}

class Polygon extends Shape {
    @Override
    void display() {
        System.out.println("Polygon is a shape");
    }
}

class Rectangle extends Polygon {
    @Override
    void display() {
        System.out.println("Rectangle is a polygon");
    }
}

class Triangle extends Polygon {
    @Override
    void display() {
        System.out.println("Triangle is a polygon");
    }
}

class Square extends Rectangle {
    @Override
    void display() {
        System.out.println("Square is a rectangle");
    }
}

public class ShapeHierarchyDemo {
    public static void main(String[] args) {
        Shape shape = new Shape();
        Polygon polygon = new Polygon();
        Rectangle rectangle = new Rectangle();
        Triangle triangle = new Triangle();
        Square square = new Square();

        shape.display();      
        polygon.display();   
        rectangle.display();  
        triangle.display();  
        square.display();   
    }
}
