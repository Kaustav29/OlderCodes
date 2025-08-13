import java.util.*;
class Anagram
  {
    public static void main(String args[])
    {
        Anagram ob = new Anagram();
        ob.comb();
    }// End of main() method
    public void comb()
    {
        Scanner sc = new Scanner(System.in);;
        String s;
        System.out.println("ENTER A WORD");
        s = sc.next();
        s.trim();
        int a[]=new int[s.length()];
        for(int i=0;i<a.length;i++)
        a[i]=1;
        int no;
        int i=a.length-1;
        do
          { no=0;
            
            for(int j=i;j>=0;j--)
             {
               if(a[j]>s.length())
                {
                  for(int m=j;m<=i;m++)
                   a[m]=1;
                 if(j!=0) a[j-1]++; else no++;
                }
            }
            
            if(no==0)
              {
               int che=0;
            
               for(int j=0;j<a.length;j++)
                 {
                 for(int k=0;k<a.length;k++)
                   {
                    if(j!=k && a[j]==a[k])
                      che++;
                   }// End of inner for loop
                 }// End of outer for loop
               if(che==0)
                {
                  for(int j=0;j<a.length;j++)
                    System.out.print(s.charAt(a[j]-1));
                  System.out.println();
                }// End of if
              }
            a[i]++;
          }while(no==0);
    }// End of comb() method
}// End of String class
