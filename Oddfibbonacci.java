import java.util.*;
class Oddfibbonacci
   {
     public static void main(String args[])
       {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER NO. OF TERMS");
        int n;
        int a = 0,b = 1,c = 0;    
        do{
               n = sc.nextInt();
             }while(n<=0);
           if (n == 1)
             System.out.print("0");
           else if (n == 2)
             System.out.print("0 , 1");
           else if (n >2)
             {
                 System.out.print("0 , 1 ,");
                 for (int i = 3; i<=n ; i++)
                 {
                 c = a+b;
                  if (c%2 == 1)
                    System.out.print(c+ " , ");
                 a = b;
                 b = c;
                }
            }
        }
    }    