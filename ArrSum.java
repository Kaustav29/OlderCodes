import java.util.*;
class ArrSum
{
   static Scanner sc = new Scanner(System.in);
   int arr[][];
   ArrSum(int a, int b)
   {
     arr = new int[a][b];
   }
   void Run()
   {
      System.out.println("ENTER ELEMENTS ONE BY ONE");
      System.out.println("ENTER ARRAY ELEMENTS ONE BY ONE");
      for(int i = 0 ; i<arr.length ; i++)
        {
         for(int j = 0 ; j<arr[0].length ; j++)
           arr[i][j] = sc.nextInt();
        }
      System.out.println("SHOWING ARRAY ELEMENTS");

      
   }
}