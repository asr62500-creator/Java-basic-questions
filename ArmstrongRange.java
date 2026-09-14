// WAP to List All Armstrong Numbers from 100 to 1000.

class ArmstrongRange
{
    public static void main(String[] args)
    {
        System.out.println("Armstrong numbers from 100 to 1000:");

        for(int num = 100; num <= 1000; num++)
        {
            int n = num;
            int sum = 0;

            while(n > 0)
            {
                int digit = n % 10;
                sum = sum + digit * digit * digit;
                n = n / 10;
            }

            if(sum == num)
            {
                System.out.println(num);
            }
        }
    }
}