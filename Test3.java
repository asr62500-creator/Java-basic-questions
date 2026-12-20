class Rectangle {

    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void area() {
        System.out.println("Area of Rectangle: " + (length * breadth));
    }
}

class Box extends Rectangle {

    int height;

    Box(int length, int breadth, int height) {

        super(length, breadth);

        this.height = height;
    }

    void volume() {
        System.out.println("Volume of Cuboid: " + (length * breadth * height));
    }

    void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Height: " + height);

        area();
        volume();
    }
}

public class Test3 {
    public static void main(String[] args) {

        Box b = new Box(10, 5, 4);

        b.display();
    }
}