abstract class Shape {
    void numberOfSides(){

    }
}
class Rectangle extends Shape{
    void numberOfSides(){
            System.out.println( "Rectangle has 4 sides");
    }
}
class Triangle extends Shape{
    void numberOfSides(){
            System.out.println( "Triangle has 3 sides");
    }
}
class Hexagon extends Shape{
    void numberOfSides(){
            System.out.println( "Hexagon has 6 sides");
    }
}
public class AbstractShapes {
    public static void main(String[] args){
    Rectangle r1 = new Rectangle();
    Triangle t1  = new Triangle();
    Hexagon h1 = new Hexagon();
    r1.numberOfSides();
    t1.numberOfSides();
    h1.numberOfSides();
    }
}