import java.util.*;
class Numword
 {
   public static void main(String args[])
      {
       Scanner sc = new Scanner(System.in);
       int n;
       do{
         System.out.println("ENTER A NUMBER");
         n = sc.nextInt();
        }while((n>=10000)||(n<0));
          if(n == 0)
          {
            System.out.println("ZERO");
            System.exit(0);
          }
       int a[] = new int[4];
       int i = 4; int c = n;
       String word[] = {"ONE","TWO","THREE","FOUR","FIVE","SIX","SEVEN","EIGHT","NINE","TEN","ELEVEN","TWELVE","THIRTEEN","FOURTEEN","FIFTEEN","SIXTEEN","SEVENTEEN","EIGHTEEN","NINETEEN","TWENTY","THIRTY","FORTY","FIFTY","SIXTY","SEVENTY","EIGHTY","NINETY","HUNDRED","THOUSAND","LAKH","MILLION"};
       while(c>0)
        {
          a[--i] = c%10;
          c = c/10;
        } 
       while(i!=0)
       {
        a[--i] = 0;
       }
           if(a[0]!=0)
              System.out.print(word[(a[0]-1)]+" "+word[28]+" ");
           if(a[1]!=0)
              System.out.print(word[(a[1]-1)]+" "+word[27]+" ");
           if(a[2]!=0)
             {
               if(a[2]>=2)
                 {
                   System.out.print(word[(a[2]+17)]+" ");
                   if(a[3]!=0)
                     System.out.print(word[(a[3]-1)]+" ");
                 }
               if(a[2] == 1)
                 System.out.print(word[(a[3]+9)]+" ");
              }
           else
              {
               if(a[2] == 0 && a[3]!=0)
                 System.out.print(word[(a[3]-1)]+" ");
              }
        }
    }   