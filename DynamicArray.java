import java.util.ArrayList;

 class DynamicArray {
    public static void main (String[] args) 
    { 
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(10);
        arr.add(20);
        arr.add(30);
        System.out.println("Dynamic Array: " + arr);

        arr.add(40);
        arr.add(50);

        arr.remove(2);

        System.out.println("New Dynamic Array: " + arr);

    }
    
}
