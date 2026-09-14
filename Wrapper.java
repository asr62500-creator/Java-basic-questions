class Wrapper
{
    public static void main(String[] args)
    {
        int a = 10;

        // Autoboxing
        Integer b = a;

        // Auto-unboxing
        int c = b;

        System.out.println("Primitive value = " + a);
        System.out.println("Wrapper value = " + b);
        System.out.println("Unboxed value = " + c);

        // String to integer conversion
        int d = Integer.parseInt("100");

        System.out.println("Converted value = " + d);
    }
}