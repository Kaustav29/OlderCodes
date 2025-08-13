
//nearest prime no.
import java.io.*;
public class Nprime
       {
    public static void main(String args[])throws IOException
       {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n;
            do{
               System.out.println("ENTER AN EVEN AND POSITIVE NO.");
               n = Integer.parseInt(br.readLine());
            }while(n<=0 || n%2!=0);
        int k = 0;int v = 0;int c = 0;
          for(int i = n;i<=0;i--)
             {
              for(int j = 1;j<=i/2;j++)
               {
                 if(i%j==0)
                  
                  c++;
                }
              if (c == 2)
                k = i;
              break;
              }
        c = 0;
          for (int i = n;i<=n*2;i++)
            {
              for(int j = 1;j<=i/2;j++)
                {
                 if(i%j==0)
                  
                  c++;
                 }
              if (c == 2)
                v = i;
              break;
            }               
         if ((n-k) <= (v-n)) 
            System.out.println("NEAREST PRIME NO.="+k);
         else
            System.out.println("NEAREST PRIME NO.="+v);
        }  
    }      
            