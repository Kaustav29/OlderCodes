//twisted prime
import java.io.*;
public class Emirp
    {
     public static void main(String args[])throws IOException
       {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       int n;
       do{
          System.out.println("ENTER MORE THAN ONE DIGIT NUMBER");
          n = Integer.parseInt(br.readLine());
         }while(n<=9);
       int x = n;
       int c =0;int r =0;
          for(int i = 2; i<=x/2 ;i++)
           {
            if (x%i==0)
             c++;
           }
       if (c==0)
       { 
           while(x>0)
           {
            r =r*10+(x%10);
            x/=10;
           }
         int z = 0;
           for(int i = 2; i<=r/2; i++)
            {
             if(r%i==0)
              z++;
            }
          if (z==0)
             System.out.println("Twisted Prime No."+ n);
           else
             System.out.println("NOT a Twisted Prime No."+n);
         }
        else
           System.out.println("Neither a Prime nor a Twisted Prime NO."+n);
        }
    }   
          
           
          
         