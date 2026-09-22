import java.util.Scanner;

class ArrayDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter " + n + " elements:");

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int sum = 0;

        System.out.println("Array elements:");

        for(int i = 0; i < a.length; i++)
        {
            System.out.println(a[i]);
            sum = sum + a[i];
        }

        System.out.println("Sum = " + sum);
        sc.close();
    }
}