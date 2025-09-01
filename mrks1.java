import java.util.*;
class mrks1
{
    String name;
    int maths, science, rollno;
    double total,avg;
    public static void main()
    {
        mrks1 obj=new mrks1();
        obj.accept();
        obj.calc();
        obj.display();
    }
    void accept()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter name: " );
        name=sc.next();
        System.out.print("Enter roll no.: " );
        rollno=sc.nextInt();
        System.out.print("Enter maths marks: " );
        maths=sc.nextInt();
        System.out.print("Enter science marks: " );
        science=sc.nextInt();
    }
    void calc()
    {
        total=maths+science;
        avg=total/2;
    }
    void display()
    {
        System.out.println("Total marks: " + total );
        System.out.print("Average marks: " + avg );
    }
}