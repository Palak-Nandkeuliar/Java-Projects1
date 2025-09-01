import java.util.*;
class grade
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        String sname;
        double maths, english, science, marks, t;
        int i=1; 
        while(i<=3)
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
           marks = t/3;
           System.out.println("Total marks: " + t);
           System.out.println("Average marks: " + marks);
           i++;
        }
    }
}