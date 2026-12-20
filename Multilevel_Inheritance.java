class Rectangle {

    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
}

class Area extends Rectangle {

    Area(int length, int breadth) {
        super(length, breadth);
    }

    int area() {
        return length * breadth;
    }
}

class Cuboid extends Area {

    int height;

    Cuboid(int length, int breadth, int height) {
        super(length, breadth);
        this.height = height;
    }

    void volume() {
        System.out.println("Area of Rectangle: " + area());
        System.out.println("Volume of Cuboid: " + area() * height);
    }
    // int volume() {
    //     return area() * height;
    // }
}

public class Multilevel_Inheritance {
    public static void main(String[] args) {

        Cuboid c = new Cuboid(10, 5, 4);
        
        c.volume();
        
        
        // System.out.println("Area of Rectangle: " + c.area());
        // System.out.println("Volume of Cuboid: " + c.volume());
    }
}