
import java.util.*;
class Month
    {
     public static void main(String arrys[])
      {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE YEAR");
        int y = sc.nextInt();
        System.out.println("ENTER THE MONTH NUMBER");
        int m = sc.nextInt();
           switch(m)
             {
              case 1:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              case 2:if ((y%4 == 0 && y%100 != 0) || (y%400 == 0))
                                   System.out.println("NO OF DAYS IN THE MONTH ARE  = 29");
                     else
                                   System.out.println("NO OF DAYS IN THE MONTH ARE  = 28");
                     break;
              case 3:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              case 4:System.out.println("NO OF DAYS IN THE MONTH ARE  = 30");
                     break;
              case 5:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              case 6:System.out.println("NO OF DAYS IN THE MONTH ARE  = 30");
                     break;
              case 7:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              case 8:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              case 9:System.out.println("NO OF DAYS IN THE MONTH ARE  = 30");
                     break;
              case 10:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              case 11:System.out.println("NO OF DAYS IN THE MONTH ARE  = 30");
                     break;
              case 12:System.out.println("NO OF DAYS IN THE MONTH ARE  = 31");
                     break;
              }//END OF SWITCH CASE
            }//END OF MAIN()
        }//END OF CLASS//       
