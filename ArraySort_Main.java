import java.util.*;
class ArraySort_Main
  {
   public static void main(String args[])
     {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER THE NUMBER OF ROWS");
      int x = sc.nextInt();
      System.out.println("ENTER THE NUMBER OF COLUMNS");
      int y = sc.nextInt();
      ArraySort ob = new ArraySort(x,y);
      ob.EnterEle();
     }
  } 
      