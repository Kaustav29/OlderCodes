import java.util.*;
class SpiralArray
  {
   void Accept()
     {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER ROWS");
      int r = sc.nextInt();
      System.out.println("ENTER COLUMNS");
      int c = sc.nextInt();
       if((r<=0)||(c<=0))
        {
         System.out.println("WRONG INPUT");   
         Accept();
        }
      int a[][] = new int[r][c];
      int s = r;
      int sp = s-1;
      int cnt = 10;
      r = 0; c = 0;
      while(sp>0)
        {
         for(int i = 1 ; i<=sp ; i++)
           a[r][c++] = cnt++;
         for(int i = 1 ; i<=sp ; i++)
           a[r++][c] = cnt++; 
         for(int i = 1 ; i<=sp ; i++)
           a[r][c--] = cnt++;
         for(int i = 1 ; i<=sp ; i++)
           a[r--][c] = cnt++;
         r++;
         c++;
         sp = sp-2;
         if(sp == 0)
           a[s/2][s/2] = s*s;
       }
      System.out.println("SHOWING SPIRAL ARRAY");
      for(int i = 0 ; i<a.length ; i++)
        {
         for(int j = 0 ; j<a[0].length ; j++)
           System.out.print(a[i][j]+" ");
         System.out.println();  
        } 
     }
   }  