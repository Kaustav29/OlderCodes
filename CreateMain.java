import java.util.*;
class CreateMain
  {
   public static void main(String s[])
     {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER LOWER LIMIT OF ASCII VALUE");
      int x = sc.nextInt();
      System.out.println("ENTER UPPER LIMIT OF ASCII VALUE");
      int y = sc.nextInt();
      System.out.println("THE RESPECTIVE CHARACTERS FOR THE GIVEN VALUES ARE :-");
      System.out.println();
      System.out.println();
      System.out.println();
      System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
      CreateChar ob = new CreateChar();
      ob.Display(x,y);
    }
}
      