import java.util.*;
class Array{
  void Accept()
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("ENTER SIZE OF ARRAY");
    int s = sc.nextInt();
    int a[]= new int[s];
    System.out.println("ENTER THE ELEMENTS OF ARRAY ONE BY ONE");
      for(int i = 1;i<s;i++)
       a[i] = sc.nextInt();
      for(int i = s-1;i>=0;i--)
       System.out.print(a[i]);
    }
}  