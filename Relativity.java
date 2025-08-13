
//theory of relativity
import java.util.*;
public class Relativity       
  {
  public static void main(String args[])       
    {
     Scanner sc = new Scanner(System.in);
     System.out.println("ENTER 1 FOR CALCULATION OF ENERGY");
     System.out.println("ENTER 2 FOR CALCULATION OF MASS");
     System.out.println("ENTER 3 FOR CALCULATION OF VELOCITY");
     int n = sc.nextInt();
       if (n==1)
       {
        System.out.println("ENTER MASS");
        int m = sc.nextInt();
        System.out.println("ENTER VELOCITY");
        int c = sc.nextInt();
        int e = m*(int)Math.pow(c,2);
        System.out.println("ENERGY = "+e);
      }
      else if (n==2)
      {
       System.out.println("ENTER ENERGY");
       int e = sc.nextInt();
       System.out.println("ENTER VELOCITY");
       int c = sc.nextInt();
       int m = ((int)Math.sqrt(e))/c;
       System.out.println("MASS = "+m);
     }
      else if (n==3)
      {
       System.out.println("ENTER ENERGY");
       int e = sc.nextInt();
       System.out.println("ENTER MASS");
       int m = sc.nextInt();
       int c = ((int)Math.sqrt(e))/m;
       System.out.println("VELOCITY = "+c);
     
     }
      else
      System.out.println("WRONG INPUT");
    }
}  