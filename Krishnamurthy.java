//Krishnamurthy number checking
import java.util.*;
class Krishnamurthy
  {
   public static void main(String args[])
      {
    Scanner sc = new Scanner(System.in);
        
          System.out.println("ENTER A NUMBER");
          int n = sc.nextInt();
        
    int x = n;int f;int s = 0;
       while(x>0)
         {
          int b = x%10;
          f = 1;
              for(int i = b;i>=1;i--){
                f=f*i;
                s=s+f;
              }
          x/=10;
         }
         if (s==n)
             System.out.println("KRISHNAMURTHY NUMBER"+n);
         else
             System.out.println("NOT A KRISHNAMURTHY NUMBER"+n);
       
       }
    }    
    