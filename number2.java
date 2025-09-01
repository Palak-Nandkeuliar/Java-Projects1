import java.util.*;
class number2
{
   public static void main()
   {
       Scanner sc=new Scanner(System.in);
       int n;
       System.out.print("Enter Number: " );
       n=sc.nextInt();
       if(n%2==0)
          System.out.println("Even");
       else 
          System.out.println("Odd");
   }
} 