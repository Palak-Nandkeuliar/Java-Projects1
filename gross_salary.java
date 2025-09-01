import java.util.*;
class gross_salary
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int i;
        double gs;
        String name[]=new String[3];
        double basic[]=new double[3];
        double bonus[]=new double[3];
        for(i=0;i<3;i++)
        {
            System.out.print("Enter name: " );
            name[i]=sc.next();
            System.out.print("Enter basic: ");
            basic[i]=sc.nextDouble();
            System.out.print("Enter bonus: ");
            bonus[i]=sc.nextDouble();
            gs=basic[i]+bonus[i];
            System.out.println("Gross salary: " + gs);
        }
    }
}