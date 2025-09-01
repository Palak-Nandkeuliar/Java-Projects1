import java.util.*;
class factorial
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int n, i, sum=0, fact=1;
        System.out.print("Enter a number: " );
        n=sc.nextInt();
        for(i=1;i<=n;i+=2)
        {
           fact=fact*i;
           sum=fact+sum;
        }
        System.out.println("The sum of factorial of a number: " + sum);
    }
}