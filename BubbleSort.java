import java.util.*;
class BubbleSort
  {
   void Sort()
     {
      Scanner sc = new Scanner(System.in);
      System.out.println("PRESS 1 FOR ASCENDING OR 2 FOR DESCENDING");
      int ch = sc.nextInt();
      System.out.println("ENTER SIZE OF ARRAY");
      int s = sc.nextInt();
      int a[] = new int[s];
      System.out.println("ENTER NUMBERS ONE BY ONE IN ANY ORDER");
        for(int i = 0; i<s ; i++)
          a[i] = sc.nextInt();
         switch(ch)
           {
             case 1:for(int i = 0; i<(s-1) ; i++)
                        {
                          for(int j = 0; i<(s-i-1) ; i++)
                           {
                             if(a[j]>a[j+1])
                               {
                                int t = a[j];
                                a[j] = a[j+1];
                                a[j+1] = t;
                            }
                        }
                      }
                      break;
             case 2:for(int i = 0; i<(s-1) ; i++)
                        {
                          for(int j = 0; i<(s-i-1) ; i++)
                           {
                             if(a[j]<a[j+1])
                               {
                                int t = a[j];
                                a[j] = a[j+1];
                                a[j+1] = t;
                            }
                        }
                      }  
                      break;
            }
      System.out.println("NUMBERS IN ARRANGED ORDER");
         for(int i = 0; i<s ; i++)
          System.out.print(a[i]);
        }
   public static void main(String args[])
       {
        BubbleSort ob = new BubbleSort();
        ob.Sort();
    }
}