import java.util.*;
class ArraySort
  {
   int arr[][];
   int r = 0;int c = 0;
   ArraySort(int a, int b)
     {
      arr = new int[a][b];
      r = a;
      c = b;
     }
   void EnterEle()
     {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER ARRAY ELEMENTS ONE BY ONE");
      for(int i = 0 ; i<r ; i++)
        {
         for(int j = 0 ; j<c ; j++)
           arr[i][j] = sc.nextInt();
        }
      System.out.println("SHOWING ARRAY ELEMENTS");
      display();
      SortEle();
      System.out.println("SHOWING SORTED ELEMENTS");
      display();
     }
   void display()
     {
      for(int i = 0 ; i<r ; i++)
        {
         for(int j = 0 ; j<c ; j++)
           System.out.print(arr[i][j]+" ");
         System.out.println();  
        }  
    }
   void SortEle()
     {
      int a[] = new int[r*c];
      int m = -1;
      for(int i = 0 ; i<r ; i++)
        {
         for(int j = 0 ; j<c ; j++)
           a[++m] = arr[i][j];     
        }
      for(int i = 0 ; i<m-1 ; i++)//SORTING
        {
         int max = i;
         for(int j = i ; j<m+1 ; j++)
           if(a[max]>a[j])
             max = j;
         int l = a[max];
         a[max] = a[i];
         a[i] = l;
        }
      m = -1;
      for(int i = 0 ; i<r ; i++)
        {
         for(int j = 0 ; j<c ; j++)
           arr[i][j] = a[++m];      
        }
   }    
 } 