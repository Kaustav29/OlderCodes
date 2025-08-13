import java.util.*;
class Ebill{
     void process(int i){
         double k = 0.00;
             if(i>0 && i<=70)
               k = i*0.50;
             else if(i<=200)
               k = (70*0.50)+(i-70)*1.00;
             else if(i<=300)
               k = (70*0.50)+(200*1.00)+(i-270)*1.50;
             else
               k = (70*0.50)+(200*1.00)+(300 * 1.50)+(i-570)*2.00;
         double as = 0.00;
               if (k>1000)
                 as = k - (k*0.10);
               else
                 as = k;
         System.out.println("PAYABLE AMOUNT Rs."+as);;
     }//end of process()
  
     public static void main(String args[]){
       Ebill ob = new Ebill();
           System.out.println("ENTER AMOUNT OF UNITS CONSUMED");
       Scanner sc = new Scanner(System.in);
       int x = sc.nextInt();
       ob.process(x);
        }//end of main()  
    }      