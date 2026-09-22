// WAP to List All Prime Numbers from 10 to 100

class PrimeRange2
{
    public static void main(String[] args)
    {
        System.out.println("Prime numbers from 10 to 100:");

        for(int num = 10; num <= 100; num++)
        {
            boolean prime = true;

            for(int i = 2; i <= num / 2; i++)
            {
                if(num % i == 0)
                {
                    prime = false;
                    break;
                }
            }

            if(prime)
            {
                System.out.println(num);
            }
        }
    }
}