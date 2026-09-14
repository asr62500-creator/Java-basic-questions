import java.util.Scanner;
class Fibonacci {
    int n;
    Fibonacci(int n) {
        this.n = n;
    }   
    void display(){
        int a=0;
        int b=1;

        for(int i=1; i<=n; i++){
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        Fibonacci f = new Fibonacci(n);
        
        f.display();
        sc.close();
    }
}