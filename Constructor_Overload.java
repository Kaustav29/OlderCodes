import java.util.*;
class Constructor_Overload{
  int x; int y;
  Constructor_Overload(int x){
        x = this.x;
        y = this.x;
    }
  
  Constructor_Overload(int x,int y){
       x = this.x;
       y = this.y;
    }
  
  int Getsquare(){
      for(int i = 1; i<=y; i++){
         x = x*x;
        }
    return x;
  }
  
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println();
}
}
    