import java.util.*;
class Pattern2
 {
  public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("ENTER LINE NUMBER - ");
    int n = sc.nextInt();
    Pattern2 ob = new Pattern2();
    ob.patron(n);
  }
  
  void patron(int l){
      for(int i=1;i<=l;i++)
       {
        System.out.print(" # ");
         for(int j=2;j<i;j++) 
         {
           if (i!=l)
              System.out.print(" O ");
           else
              System.out.print(" # ");
            }
              if(i!=1)
              System.out.print(" # ");
         System.out.println();
        }
    }
}  