import java.util.*;
class Trifibbonacci
      {
        void sum()
            {
              Scanner sc = new Scanner(System.in);
              System.out.println("ENTER NO. OF TERMS :)");
              int n = sc.nextInt();
              System.out.println("YOUR TRI - FIBBONACCI SERIES :D");
              int a = 0,b = 1,c = 2,d = 0;
                  if(n == 1)
                    System.out.print("0");
                  else if(n == 2)  
                    System.out.print("0 , 1");            
                  else if(n == 3)
                    System.out.print("0 , 1 , 2");
                  else if( n>3 ){
                       System.out.print("0 , 1 , 2 , ");
                          for (int i = 4;i<=n;i++){
                             d = a+b+c;
                              if(i == n)  
                               System.out.println(d);
                               else
                               System.out.print(d + " ,");
                             a=b;
                             b=c;
                             c=d;
                            }
                        }
                    }
                  
        public static void main(String arrays[])
          {
            Trifibbonacci ob = new Trifibbonacci();
            ob.sum();
        }
    }   