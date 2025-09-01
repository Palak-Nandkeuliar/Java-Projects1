import java.util.*;
class mrks
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        String sname;
        double maths, english, science, avg, t;
        int i; 
        for(i=1;i<=3;i++)
        {
           System.out.print("Enter Student's Name: " );
           sname=sc.next();
           System.out.print("Enter Maths Marks: " );
           maths=sc.nextDouble();;
           System.out.print("Enter English Marks: " );
           english=sc.nextInt();
           System.out.print("Enter Science Marks: " );
           science=sc.nextInt();
           t = maths+science+english;
           avg = t/3;
           System.out.println("Total marks: " + t);
           System.out.println("Average marks: " + avg);
        }
    }
}