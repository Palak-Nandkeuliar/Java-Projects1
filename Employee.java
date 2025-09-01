import java.util.*;
class Employee
{
   public static void main()
   {
       Scanner sc=new Scanner(System.in);
       String name;
       long n;
       double tax=0.0; 
       System.out.print("Enter Employee Name: " );
       name=sc.next();
       System.out.print("Enter income: " );
       n=sc.nextInt();
       if(n>=100001 && n<=150000)
       {
           tax=n*10/100;
       }
       else if(n>=150001 && n<=250000)
       {
           tax=n*20/100;
       }
       else if(n>=250001)
       {
           tax=n*30/100;
       }
       System.out.println("Employee Name: " + name);
       System.out.println("Tax: " + tax);
} 
}