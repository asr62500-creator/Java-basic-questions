class Greatest 
{ 
    public static void main(String[] args) 
    { 
        if (args.length != 3) 
        { 
            System.out.println("Please provide exactly three numbers."); 
            return; 
        } 
 
        int a = Integer.parseInt(args[0]); 
        int b = Integer.parseInt(args[1]); 
        int c = Integer.parseInt(args[2]); 
 
        int greatest; 
 
        if (a >= b && a >= c) 
        { 
            greatest = a; 
        } 
        else if (b >= a && b >= c) 
        { 
            greatest = b; 
        } 
        else 
        { 
            greatest = c; 
        } 
 
        System.out.println("Greatest number = " + greatest); 
    } 
}