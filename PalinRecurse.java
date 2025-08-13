import java.util.*;
class PalinRecurse
{
   String str;
   String RevStr;
   void Input()
   {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER A STRING");
      str = sc.next();
      RevStr = Reverse(0);
      if(str == RevStr)
        System.out.println("PALINDROME");
      else
        System.out.println("NOT A PALINDROME");  
   }
   String Reverse(int i)
   {
     if(i == str.length()-1)
       return "";
     char ch =  str.charAt(i);
     return  (ch+ Reverse(i++));
   }
}
