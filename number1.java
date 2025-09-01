import java.util.*;
class number1
{
   public static void main()
   {
       Scanner sc=new Scanner(System.in);
       int n;
       System.out.print("Enter Number: " );
       n=sc.nextInt();
       if(n>0)
          System.out.println("Positive");
       else if(n<0)
          System.out.println("Negative");
       else 
          System.out.println("Zero");
   }
} 