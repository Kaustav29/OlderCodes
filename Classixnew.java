import java.util.*;
class Classixnew
  {
    public static void main(String args[]){
      Scanner sc = new Scanner(System.in);      
        System.out.println("ENTER A ONE DIGIT NO.");
      int a = sc.nextInt(); 
        System.out.println("ENTER Another ONE DIGIT NO.");
      int b = sc.nextInt();
      int c = (a<<3)+(b>>5);
        System.out.println("Shift addition Result ="+c);
    }
}    