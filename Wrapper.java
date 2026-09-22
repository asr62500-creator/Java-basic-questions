class Wrapper
{
    public static void main(String[] args)
    {
        int a = 10;
        Integer b = a;// Autoboxing
        int c = b; // Auto-unboxing

        System.out.println("Primitive value = " + a);
        System.out.println("Wrapper value = " + b);
        System.out.println("Unboxed value = " + c);

        // String to integer conversion
        int d = Integer.parseInt("100");

        System.out.println("Converted value = " + d);


        // String name = "Alice";
        // System.out.println(name.getClass());
        
    }
}