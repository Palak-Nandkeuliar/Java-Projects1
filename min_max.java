import java.util.*;
class min_max
{
    public static void main()
    {
        int num[]=new int[5];
        int min=0, max=0;
        for(int j=0;j<5;j++)
        {
            Scanner sc =new Scanner(System.in);
            num[j]=sc.nextInt();
        }
        for(int i=0;i<5;i++)
        {
            if(i==0)
            {
               min=num[i];
               max=num[i];
            }
            else
            {  
               if(max<num[i])
                  max=num[i];
               if(min>num[i])
                  min=num[i];
            }
        }
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}