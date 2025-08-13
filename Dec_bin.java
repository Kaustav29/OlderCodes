//decimal to binary
import java.util.*;
public class Dec_bin       
  {
 public static void main(String args[])       
    {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter a decimal no.");
     int n = sc.nextInt();
     int k = n;
     int s = 0;int c = 0;
     while (k>0)
     {
       int b = k%2;
       s+=b*(int)Math.pow(10,c);
       c++;
       k/= 2;
     }
     System.out.println("binary no." + s);
    }
}  
   