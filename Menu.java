import java.util.*;
public class Menu       
  {
 public static void main(String args[])       
    {
     Scanner sc = new Scanner(System.in);
        System.out.println("press 1 for addition");
        System.out.println("press 2 for subtraction"); 
        System.out.println("press 3 for multiplication");
        System.out.println("press 4 for division");
        System.out.println("press 5 for remainder");
        System.out.println("press anything to exit");
     int a = sc.nextInt();
     int b = sc.nextInt();
        System.out.println("enter your choice");
     int c = sc.nextInt();
     int x = 0;
     switch (c)
      {
       case 1: x=a+b;
               break;
       case 2: x=a-b;
               break;
       case 3: x=a*b;
               break; 
       case 4: x= a/b;
               break;
       case 5: x=a%b;
               break; 
       default: System.exit(0);
    }//end of switch
       System.out.println("result ="+x);
    }//end of main()
}//end of class