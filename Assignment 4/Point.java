import java.util.Scanner;

public class Point {
    private int x;
    private int y;

    public Point() {

    }

    public void setPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void printPoint() {
        System.out.println("Value of X : " + this.x);
        System.out.println("Value of Y : " + this.y);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = scanner.nextInt();

        System.out.print("Enter y: ");
        int y = scanner.nextInt();

        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();

        Circle c = new Circle(x, y, radius);

        System.out.println("Circle center is (" + c.getX() + "," + c.getY() + ")");
        System.out.println("Radius is " + c.getRadius());
        System.out.printf("Area is %.2f\n", c.area());

        scanner.close();
    }

}

class Circle extends Point {
    private double radius;

    public Circle(int x, int y, double radius){
        setPoint(x, y);
        if(radius > 0) {
            this.radius = radius;
        }
        else{
            this.radius = 1;
        }
    }

    public void setRadius(double radius){
        if(radius > 0)
            this.radius = radius;
        else
            this.radius = 1;
    }

    public double getRadius(){
        return this.radius;
    }

    public double area(){
        return Math.PI * radius * radius;
    }
}


