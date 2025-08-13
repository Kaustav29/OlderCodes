//LCM OF DIGITS
import java.util.*;
class Lcm
  {
    void Digit(int n)
     {
       int a = n%10;
       n = n/10;
       int b = n%10;
       int c = n/10;
       int lcm = 0;
       int hcf = 0;
       int m = Max(a,b,c);
           for(int i = 1;i<=m;i++)
            {
              if((a%i == 0) && (b%i == 0) && (c%i == 0))
                hcf = i;
            }
       lcm = (a*b*c)/hcf;
       System.out.println("LCM OF THE DIGITS = "+lcm);
    }//END OF DIGIT()
     int Max(int a,int b,int c)
       {
         int max = 0;
           if(a>b){
               if(a>c)
                max = a;
               else
                max = c;
            }
           else
            max = b;
         return max;
        }
    public static void main(String args[])
     {
       Scanner sc = new Scanner(System.in);
       int x;
       do{
           System.out.println("ENTER A 3 DIGIT POSITIVE NUMBER");
           x = sc.nextInt();
        }while((x<=99)||(x>=1000));
       Lcm ob = new Lcm();
       ob.Digit(x);
    }//END OF MAIN()
}//END OF CLASS
