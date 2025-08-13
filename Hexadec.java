
//decimal to hexadecimal
import java.util.*;
class Hexadec
    {
      public static void main(String args[])  
         {
          Scanner sc = new Scanner(System.in);
          int n;
              do{
                 System.out.println("enter a no.");
                 n = sc.nextInt();
              }while(n<=0);
          int x = n; String k = "";
              while(x>0)
               {
                int b = x%10;
               if(b == 10)
                 k = "A"+k;
               else if(b == 11)
                 k = "B"+k;
               else if(b == 12)
                 k = "C"+k;
               else if(b == 13)
                 k = "D"+k;
               else if(b == 14)
                 k = "E"+k;
               else if(b == 15)  
                 k = "F"+k;
               else
                 k = b + k;
               x = x/16;
            }
          System.out.println("ORIGINAL NO."+ n);   
          System.out.println("HEXADECIMAL NO."+k);
        }//end of main()
    }//en
             