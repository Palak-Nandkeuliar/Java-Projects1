import java.util.*;
class factor
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int n, i;
        System.out.print("Enter a number: " );
        n=sc.nextInt();
        System.out.println("The factor are: ");
        for(i=1;i<=n;i++)
        {
           if(n%i==0)
              System.out.println(i);
        }
    }
}