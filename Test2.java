class Rectangle {

    final void display() {
        System.out.println("This is Rectangle");
    }
}

class Square extends Rectangle {
    // void display() {
    //     System.out.println("This is Square");
    // }
}

public class Test2 {
    public static void main(String[] args) {

        Square s = new Square();

        s.display();
    }
}