import java.util.*;
class gross
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        gross obj=new gross();
        double basic, bonus;
        System.out.print("Enter basic: " );
        basic=sc.nextDouble();
        System.out.print("Enter bonus: " );
        bonus=sc.nextDouble();
        obj.sal(basic, bonus);
    }
    void sal(double ba, double bo)
    {
        double gross=ba+bo;
        System.out.println("Gross salary: " + gross);
    }
}