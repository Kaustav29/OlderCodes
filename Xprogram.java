//x pattern
import java.io.*;
class Xprogram
       {
       public static void main(String args[])throws IOException
            {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("ENTER A LINE NO.");
            int n = Integer.parseInt(br.readLine());
              for(int i=1;i<=n;i++)
               {
                for(int j=1;j<=n;j++)
                {
                  if (i==j || (i+j)==(n+1))
                     System.out.print("xxxxxxx");
                  else
                     System.out.print(" ");
                 }
                System.out.println();
            }
        }
    } 
            