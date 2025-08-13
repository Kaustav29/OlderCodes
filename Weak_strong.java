
//armstrong and weakarm no. checkimg
import java.util.*;
class Weak_strong
 {
  public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("PRESS 1 FOR ARMSTRONG NO. CHECKING");
    System.out.println("PRESS 2 FOR WEAKARM NO. CHECKING");
    System.out.println("ENTER YOUR CHOICE");
    int x = sc.nextInt();
    System.out.println("ENTER A NO.");
    int n = sc.nextInt();
    switch(x)
    {
          case 1:int l = n;int y = n;
                 int s = 0;int c = 0;
                   while (l>0)
                   {
                    c++;
                    l/=10;
                   }
                   while (y>0)
                   {
                    int p =y%10;
                    s = s+(int)Math.pow(p,c);
                    y/=10;
                   }
                 if (s==n)
                   System.out.println(" ARMSTRONG no." + n);
                 else
                   System.out.println("NOT AN ARMSTRONG NO."+ n);
                 break;
          case 2 :int z = n;int t = n;
                  int d = 0;int h = 0;
                    while (z>0)
                    {
                    d++;
                    z/=10;
                    }
                    while (t>0)
                    {
                     int p = t%10;
                     h = h+(int)Math.pow(p,d);
                     d--;
                     t/= 10;
                    }
                  if(h==n)
                   System.out.println(" WEAKARM no." + n);
                  else
                   System.out.println(" NOT A WEAKARM no." + n);
                  break;
         } 
        }
    }  
           
            