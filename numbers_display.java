import java.util.*;
class numbers_display
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
        System.out.println("Numbers menu: ");
        System.out.println("1. Palindrome number");
        System.out.println("2. Reverse number");
        System.out.println("3. Sum of digits");
        System.out.println("4. Neon number");
        System.out.println("5. Exit");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
            case 1: int n, rev=0, d, temp;
                System.out.print("Enter number: " );
                n=sc.nextInt();
                temp=n;
                while(n!=0)
                {
                    d=n%10;
                    rev=rev*10+d;
                    n=n/10;
                }
                if(temp==rev)
                   System.out.println("Palindrome number" );  
                else
                   System.out.println("Not a Palindrome number" );
                break;   
            case 2: int n1, rev1=0, d1;
                System.out.print("Enter number: " );
                n1=sc.nextInt();
                while(n1!=0)
                {
                    d1=n1%10;
                    rev1=rev1*10+d1;
                    n1=n1/10;
                }
                System.out.println("The reverse number is: " + rev1);
                break;
            case 3: int n2, sum=0, d2;
                System.out.print("Enter number: " );
                n2=sc.nextInt();
                while(n2!=0)
                {
                   d2=n2%10;
                   sum=sum+d2;
                   n2=n2/10;
                }
                System.out.println("The sum of digits is: " + sum);
                break;
            case 4: int n3, sq, sum1=0, d3;
                System.out.print("Enter number: " );
                n3=sc.nextInt();
                while(n3!=0)
                {
                   d3=n3%10;
                   sq=n3*n3;
                   sum1=sum1+d3;
                   n3=n3/10;
                }
                if(n3==sum1)
                   System.out.println("Neon number" );  
                else
                   System.out.println("Not a Neon number" );
                break;
            case 5: break;        
            default: System.out.println("Wrong input");
                 break;
        }
    }while(choice!=5);
}
}