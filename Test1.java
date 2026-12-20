import java.util.Scanner;

class base_rectangle {

    double width;
    double length;

    Scanner scr = new Scanner(System.in);
    void get_lb() {

        System.out.println("Enter the length of the rectangle ");
        length = scr.nextDouble();

        System.out.println("Enter the width of the rectangle ");
        width = scr.nextDouble();
    }

    void test() {
        System.out.println("Area is : " + width * length);
    }
}

class der_rectangle extends base_rectangle {

    void test() {
        System.out.println("Perimeter is " + 2 * (width + length));
    }
}

class Test1 {

    public static void main(String args[]) {

        der_rectangle r = new der_rectangle();

        r.get_lb();
        r.test();
    }
}