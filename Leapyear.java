
import java.util.*;
class Leapyear
    {
      void isleap(int yy){
          if ((yy%4 == 0 && yy%100 != 0) || (yy%400 == 0))
             System.out.println("YEAR ENTERED IS A LEAP YEAR");
          else
             System.out.println("YEAR ENTERED IS NOT A LEAP YEAR");
            }
      
      public static void main(String arys[])
        {
         Leapyear ob = new Leapyear();
         Scanner sc = new Scanner(System.in);
         int n;
          do{
             System.out.println("ENTER A YEAR FOR THE CHECKING OF A LEAP YEAR");
             n = sc.nextInt();
          }while(n<=9);
         ob.isleap(n);
        }
    }   
        