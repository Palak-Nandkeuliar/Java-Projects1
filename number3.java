import java.util.*;
class number3
{
   public static void main()
   {
       Scanner sc=new Scanner(System.in);
       int n;
       System.out.print("Enter Number: " );
       n=sc.nextInt();
       if(n%5==0)
          System.out.println("Multiple of 5 ");
       else 
          System.out.println("Not a multiple of 5");
   }
} 