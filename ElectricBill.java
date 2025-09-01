import java.util.*;
class ElectricBill
{
    String n;
    int units;
    double bill;
    void ElectricBill()
    {
        n="";
        bill=0.0;
    }
    void main()
    {
        ElectricBill obj =new ElectricBill();
        obj.input();
        obj.calculate();
        obj.accept();
    }
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter customer's name: " );
        n=sc.next();
        System.out.print("Enter the number of units consumed: " );
        units=sc.nextInt();
    }
    void calculate()
    {
        if(units>=100)
           bill=units*2.00;
        else if(units<100 && units>=200)
           bill=units*3.00;
        else if(units<200 && units>=300)
           bill=units*5.00;
        else if(units<300)
           bill=units*2.5/100+units;
    }
    void accept()
    {
        System.out.println("Name of the cutomer: " + n);
        System.out.println("Number of units consumed: " + units);
        System.out.println("Bill amount: " + bill);
    }
}