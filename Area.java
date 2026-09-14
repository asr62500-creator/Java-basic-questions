class Rectangle
{
    int length;
    int breadth;

    Rectangle(int l, int b)
    {
        length = l;
        breadth = b;
    }
    int area(){
        return length * breadth;
    }
    Rectangle Large(Rectangle r1){
        return r1.area() > area() ? r1 : this;
    }
}
