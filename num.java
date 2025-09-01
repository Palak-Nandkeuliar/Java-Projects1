import java.util.*;
class num
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int i;
        String name[]=new String[5];
        int mrks[]=new int[5];
        for(i=0;i<5;i++)
        {
            System.out.print("Enter name: " );
            name[i]=sc.next();
            System.out.print("Enter marks: ");
            mrks[i]=sc.nextInt();
        }
    }
}