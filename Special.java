//SPECIAL NUMBER PRINTING
import java.util.*;
class Special
   {
    void Get(){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER LOWER LIMIT");
        int l ;
         do{
            l = sc.nextInt();
        }while(l<=0);
        System.out.println("ENTER UPPER LIMIT");
        int u;
        do{
            u = sc.nextInt();
        }while((u<=0)&&(u<=l));
           for(int i = l; i<=u;i++)
           {
             int a = i;int s = 0;
               while(a>0)
                 {
                  int f =1;
                  int b = a%10;
                   for(int j = 1;j<=b;j++)
                        f =f *j;
                  s = s + f;
                  a/=10;
                }
               if(s == i)
                 System.out.println("SPECIAL NO. = "+i);
                }
       }//END OF GET()
    public static void main(String args[])
      {
        Special ob = new Special();
        ob.Get();
    }//END OF MAIN()
}//END OF CLASS
      