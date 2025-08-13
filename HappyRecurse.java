import java.util.*;
class HappyRecurse
{
  private int n;
  HappyRecurse(int nn)
  {
    n = nn;
  }
  void Execute()
  {
    while(n>9)
    {
      n = sum_of_digSq(n);
    }
    if(n == 1)
      System.out.println("HAPPY NUMBER");
    else
      System.out.println("NOT A HAPPY NUMBER");
  }
  int sum_of_digSq(int a)
  {
    if(a==0)
      return 0;
    else
      return ((a%10)*(a%10)+sum_of_digSq(a/10));
  }
} 