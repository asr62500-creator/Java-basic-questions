import java.util.Scanner;

class Rectangle
{
    double width;
    double length;

    Scanner sc = new Scanner(System.in);
    void get_lb()
    {
        System.out.println("Enter the length of the rectangle ");
        length = sc.nextDouble();

        //finding the area and volume of the rectangle
        System.out.println("Enter the width of the rectangle ");
        width = sc.nextDouble();
    }

    void area()
    {
        System.out.println("Area is : " + width * length);
    }
}

class Cuboid extends Rectangle
{
    double height;

    Scanner sc = new Scanner(System.in);

    void get_h()
    {
        System.out.println("Enter the height of the rectangle ");
        height = sc.nextDouble();
    }

    void volume()
    {
        System.out.println("Volume is : " + width * length * height);
    }
}

class RectangleCuboid
{
    public static void main(String args[])
    {
        Cuboid c1 = new Cuboid();

        System.out.println("Base class methods are called ");
        c1.get_lb();       // base class method is called
        c1.area();

        System.out.println("Derived class methods are called ");
        c1.get_h();        // derived class method is called
        c1.volume();
    }
}