import java.util.*;
class marks
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int marks;
        String sname;
        System.out.print("Name of the student: " );
        sname=sc.next();
        System.out.print("Enter marks: " );
        marks=sc.nextInt();
        if(marks>=35)
           System.out.println("Pass");
        else
           System.out.println("Fail");
    }
}