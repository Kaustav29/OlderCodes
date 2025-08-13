import java.util.*;
class Triangular
  {
   void Accept()//METHOD 1
      {
       Scanner sc = new Scanner(System.in);
       System.out.println("ENTER LOWER RANGE");
       int l;   
            do{
             l = sc.nextInt();
            }while(l<=0);
       System.out.println("ENTER UPPER RANGE");
       int u;
            do{
             u = sc.nextInt();
            }while(u<=0);
       System.out.println(" THE TRIANGULAR NOS. IN THE GIVEN RANGE ARE :-");     
            for(int i = l;i <= u; i++)
              {
                int s = 0;
                for(int j = 1;j <= (i-1); j++){
                   if(s == i)
                     System.out.print(i+" ");
                   s = s+i; 
                    }  
                }
            }
   public static void main(String args[])
     {
      Triangular ob = new Triangular();
      ob.Accept();
     }
    } 