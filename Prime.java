//prime no. checking
import java.util.*;
class Prime {
 public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("ENTER A NUMBER");
    int n = sc.nextInt();
    int c = 0;
    for (int i = 2; i<=n/2 ; i++)
    {
      if(n%i==0)
       c++;
    }
    if (c==2)
     System.out.println("PRIME NUMBER"+ n);
    else
     System.out.println("NOT A PRIME NUMBER" + n);
    }
}   
