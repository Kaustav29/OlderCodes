//CHECKING OF VALID DATE
import java.util.*;
class DateValid
  {
   public int day; 
   public int mon;
   public int year;
    public void Date()
     {
      day = 1;
      mon = 1;
      year = 2015;
     }
    void Date(int day,int month,int year)
    {
        this.day = day;
        this.mon = month;
        this.year = year;
    }   
    boolean isLeap()
    {
       if(isValid())
           return false;
       if ((year%4 == 0 && year%100 != 0) || (year%400 == 0))
           return true;   
         else
           return false;
    }
    boolean isValid()
     {
       if(!(mon>=1 && mon<=12))
        return false;
       int a = year;
       int x = 0;
          while(a>0)
          {
            a = a/10;
            x++;
          }
          if(x!=4)
             return false;
       if(mon == 1 || mon == 3 || mon == 5 || mon == 7 || mon == 8 || mon == 10 || mon == 12)
         {
           if(day<1 || day>31)
              return false;
            }
       else
         {
            if(day<1 || day>30)
              return false;
         }
       return true;
      } 
    static void checkDate()
     {
       Scanner sc = new Scanner(System.in);
       System.out.println("ENTER A DAY");
       int dd = sc.nextInt();
       System.out.println("ENTER A MONTH");
       int mm = sc.nextInt();
       System.out.println("ENTER A YEAR");
       int yy = sc.nextInt();
       DateValid ob = new DateValid();
       ob.Date(dd,mm,yy);
          if(ob.isValid())
            System.out.println("VALID DATE");
          else
            System.out.println("NOT A VALID DATE");
          if(ob.isLeap())
             System.out.println("LEAP YEAR");
          else
             System.out.println("NOT A LEAP YEAR");
     }
  }    