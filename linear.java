import java.util.*;
public class linear
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int i,flag=0,n;
        int num[]= {1,2,3,4,5,6,7,8,9,10};
        System.out.print("Enter the number to be searched: " );
        n=sc.nextInt();
        for(i=0;i<10;i++)
        {
            if(num[i]==n)
            {
                flag++;
                break;
            }
        }
        if(flag==1)
           System.out.println("Element found");
        else
           System.out.println("Element not found");
    }
}