import java.util.*;
class kids
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int age;
        System.out.print("Enter age: " );
        age=sc.nextInt();
        if(age<=5)
          System.out.println("Toddler");
        else if(age>=6&&age<=12)
           System.out.println("Kids");
        else if(age>=13&&age<=18)
            System.out.println("Youngsters");
        else
            System.out.println("Adults");
    }
}