import java.util.*;
class Consecutive
  {
   private int LargestSet(int a[])
     {
       int maxSize = 0;int size = 1;
       for(int i = 0;i<a.length;i++)
       {
        size = 1;
          for(int j = i;j<a.length-1;j++)
           {
            if((a[j]+1)==a[j+1])
               ++size;
            else
              break;
            }
        if(size>maxSize)
          maxSize = size;
        }
       return maxSize;
    }
   private void PrintSet(int a[])
     {
      int s = LargestSet(a);
      System.out.println("THE CONSECUTIVE NUMBERS ARE:-");
      for(int i = 0;i<a.length;i++)
        {
            boolean c= false;
            if((i+s)<=a.length)
              {
                for(int j = i;j<(i+s-1);j++)
                {
                  if((a[j]+1)==(a[j+1]))
                    c = true;
                  else
                  
                    c = false;
                  break;
                }
                for    