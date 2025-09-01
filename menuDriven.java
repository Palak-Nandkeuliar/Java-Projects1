import java.util.*;
class menuDriven
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in); 
        int choice;
        do{
        System.out.println("Calculator menu: ");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
            case 1: int z=100+20;
                    System.out.println("The sum is " +z);
                    break;
            case 2: int x=100-20;
                    System.out.println("The difference is " +x);
                    break;
            case 3: int a=100*20;
                    System.out.println("The product is " +a);
                    break;
            case 4: int b=100/20;
                    System.out.println("The quoteint is " +b);
                    break;
            case 5: break;        
            default: System.out.println("Wrong input");
                    break;
        }
    }while(choice!=5);
}
}