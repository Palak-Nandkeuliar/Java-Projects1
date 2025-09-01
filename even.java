import java.util.*;
class even
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int n, i;
        System.out.print("Enter a number: " );
        n=sc.nextInt();
        for(i=2;i<=n;i+=2)
        {
           System.out.println(i);
        }
    }
}