import java.util.*;
class Neon
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int n, sq, sum=0, d;
        System.out.print("Enter number: " );
        n=sc.nextInt();
        while(n!=10)
        {
            d=n%10;
            sq=n*n;
            sum=sum+d;
            n=n/10;
        }
        System.out.println("The neon number is: " + n);
    }
}