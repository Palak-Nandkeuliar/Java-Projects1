import java.util.*;
class employee1
{
    String ename;
    int eno, age;
    double basic, net;
    void employee1()
    {
        ename="";
        net=0.0;
        basic=0.0;
    }
    void main()
    {
        employee1 obj=new employee1();
        obj.accept();
        obj.calculate();
        obj.print();
    }
    void accept()
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter employee's name: " );
        ename=sc.next();
        System.out.print("Enter employee's phone number: " );
        eno=sc.nextInt();
        System.out.print("Enter employee's age: " );
        age=sc.nextInt();
        System.out.print("Enter employee's basic salary: " );
        basic=sc.nextDouble();
    }
    void calculate()
    {
        double hra=18.5/100*basic;
        double da=17.45/100*basic;
        double pf=8.10/100*basic;
        net=basic+hra+da-pf;
        if(age>=50)
           net+=5000;
    }
    void print()
    {
        System.out.println("Employee's name: " + ename);
        System.out.println("Employee's phone number: " + eno);
        System.out.println("Employee's age: " + age);
        System.out.println("Employee's basic salary: " + basic);
        System.out.println("Employee's net: " + net);
    }
}