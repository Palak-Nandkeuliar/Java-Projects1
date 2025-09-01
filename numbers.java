import java.util.*;
class numbers
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in); 
        int choice;
        int n1=0, n2=0, n3=0;
        System.out.println("Number menu: ");
        System.out.println("1. Even or odd");
        System.out.println("2. Multiple of 5 or not");
        System.out.println("3. Two digit of number or not");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
           case 1:
             System.out.print("Enter a number: " );
             n1=sc.nextInt();
             if(n1%2==0)
                System.out.println("Even");
             else 
                System.out.println("Odd");
             break;
           case 2:
             System.out.print("Enter a number: " );
             n2=sc.nextInt();  
             if(n2%5==0)
                System.out.println("Multiple of 5 ");
             else 
                System.out.println("Not a multiple of 5");
             break;
           case 3:
             System.out.print("Enter a number: " );
             n3=sc.nextInt();  
             if(n3>9 && n3<100)
                System.out.println("Two digit number");
             else 
                System.out.println("Not a two digit number");
             break;   
           default: System.out.println("Wrong input");
                     break;
        }
    }
}