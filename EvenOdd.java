import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner ( System.in);
        int i=0;
        int j=100;
        System.out.println("Even numbers between " + i + " and " + j + ":");
        for(int n=i; n<=j; n++){
            if (n%2==0){
                System.out.print(n + " ");
            }
        }
        System.out.println(); // for new line to separate even and odd numbers
        System.out.println("Odd numbers between " + i + " and " + j + ":");
        for(int n=i; n<=j; n++){
            if (n%2!=0){
                System.out.print(n + " ");
            }
        sc.close();
        }
    }
    
}
