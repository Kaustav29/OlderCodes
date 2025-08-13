import java.util.*;
class HcfRecurse
{
  void Accept()
  {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER TWO NUMBERS");
      int x = sc.nextInt();
      int y = sc.nextInt();
      int hcf = Hcf(x,y);
      int lcm = (x*y)/hcf;
      System.out.println("HCF = "+hcf);
      System.out.println("LCM = "+lcm);
  }
  int Hcf(int  a, int b)
  {
     if(a>b)
       return Hcf(a-b,b);
     else if(b>a)
       return Hcf(a,b-a);
     else
       return a;
  }
}