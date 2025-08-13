import java.util.*;
class encoder
{
    String z="";
    public void accept()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("\nEnter the word: ");
        String s=sc.next();
        s=changecase(s);
        encode(s);
        display();
    }
    
    public void display()
    {
        System.out.println("The encoded word is: "+z);
    }

    public String changecase(String s)
    {
        String z1="";
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            int k=(int)ch;
            k=k>96&&k<123?k-32:k+32;
            z1+=(char)k;
        }

        return z1;
    }

    public void encode(String s)
    {
        String copy=s;
        
        for(int i=0;i<s.length()-1;i++)
        {
            char ch=s.charAt(i);
            char ch1=s.charAt(i+1);
            
            if(ch!=ch1)
            {
                z=z+ret(ch);
            }
            else
            {
                z=z+ret(ch);
                z=z+ret(z.charAt(z.length()-1));
                i=i+1;
            }
        }
        z=z+ret(s.charAt(s.length()-1));
       
    }

    public char ret(char ch)
    {
        char ch1='A';
        
            //upper case
        
        if(ch>='U')
            ch1='A';
        if(ch>='A'&&ch<'E')
            ch1='E';
        if(ch>='E'&&ch<'I')
            ch1='I';
        if(ch>='I'&&ch<'O')
            ch1='O';
        if(ch>='O'&&ch<'U')
            ch1='U';
            
            //lower case 
            
        if(ch>='u')
            ch1='a';
        if(ch>='a'&&ch<'e')
            ch1='e';
        if(ch>='e'&&ch<'i')
            ch1='i';
        if(ch>='i'&&ch<'o')
            ch1='o';
        if(ch>='o'&&ch<'u')
            ch1='u';

        return ch1;
    }
}