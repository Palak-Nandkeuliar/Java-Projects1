import java.util.*;
class distinction
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.print("Enter the angle degree: " );
        a=sc.nextInt();
        if(a==90)
          System.out.println("Right angle");
        else if(a==180)
          System.out.println("Straight angle");
        else if(a>=0&&a<=90)
           System.out.println("Acute angle");
        else if(a>=90&&a<=180)
           System.out.println("Obtuse angle");
    }
} 