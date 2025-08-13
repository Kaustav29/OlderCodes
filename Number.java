//even odd and positive negative no.
import java.io.*;
public class Number
       {
       public static void main(String args[])throws IOException
            {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n;
              System.out.println("enter any no.");
            n = Integer.parseInt(br.readLine());
             if(n%2==0)
             {if(n>0)
                System.out.println("even and positive no."+n);
              else
                System.out.println("even and negative no."+n);
              }
                else
              {if(n>0)
                 System.out.println("odd and positive no."+n);
               else
                 System.out.println("odd and negative no."+n);
                }
            }//end of main()
        }//end of class  
