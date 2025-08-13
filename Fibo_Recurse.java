import java.util.*;
class Fibo_Recurse
{
    private int n;
    private int c = 0;
    void AcceptLim()
    {
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("ENTER NO OF TERMS");
            n = sc.nextInt();
        }while(n<=0);
        System.out.println("FIBONACCI SERIES UPTIL "+n+" TERMS:-");
        Recurse(0);
    }
    void Recurse(int a)
    {
      if(c == n)
        return;
      else
      {
        c++;int b = a;
        if(a == 0)
        {
          System.out.print(a+" 1");
          a = 1;
          Recurse(1);
        }
        System.out.print(a+" ");
        Recurse(a+b);
      }
    }
}