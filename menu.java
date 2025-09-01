import java.util.*;
class menu
{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Prime number");
        System.out.println("2. Automorphic number");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        switch (choice) {
            case 1:int flag = 0;
                   for (int i = 1; i <= num; i++) {
                       if (num % i == 0) 
                           flag++;
                   }
                   if (flag == 2) 
                       System.out.println(num + " is Prime");
                   else
                       System.out.println(num + " is not Prime");
                   break;

            case 2:int numCopy = num;
                   int sq = num * num;
                   int d = 0;
                  while(num > 0) 
                  {
                    d++;
                    num /= 10;
                  }
                  int ld = (int)(sq % Math.pow(10, d));
                 if (ld == numCopy)
                     System.out.println(numCopy + " is automorphic");
                 else
                     System.out.println(numCopy + " is not automorphic");
                 break;
            default: System.out.println("Incorrect Choice");
                     break;
        }
    }
}