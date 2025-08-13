import java.util.*;
import java.io.*;
class cricket{
    Scanner sc=new Scanner(System.in);
    int ch,randch,randcomp,ch1,tch,randtch,a;
    String t="",t1="";
    void team(){         
        System.out.println(" \nTHERE ARE 14 COUNTRIES IN THE LEAGUE ");       
        do{
            do{
                for(int i=0;i<=150;i++)
                    System.out.print("-");    
                System.out.println(" \n\tTEAMS-->>");                  
                System.out.println();   
                System.out.println(" 1.INDIA\t2.PAKISTAN ");
                System.out.println(" 3.AUSTRALIA\t4.NEW ZEALAND ");
                System.out.println(" 5.WEST INDIES\t6.SOUTH AFRICA");
                System.out.println(" 7.SRI LANKA\t8.BANGLADESH ");
                System.out.println(" 9.CANADA\t10.NETHERLANDS ");
                System.out.println(" 11.USA\t\t12.KENYA ");
                System.out.println(" 13.ENGLAND\t14.ZIMBABWE ");             
                for(int i=0;i<=150;i++)
                    System.out.print("-");  
                System.out.println(" \nCHOOSE YOUR TEAM ");
                tch=sc.nextInt();
            }while(tch>14);
            if(tch==1)
                t+="INDIA";
            if(tch==2)
                t+="PAKISTAN";
            if(tch==3)
                t+="AUSTRALIA";
            if(tch==4)
                t+="NEW ZEALAND";
            if(tch==5)
                t+="WEST INDIES";
            if(tch==6)
                t+="SOUTH AFRICA";
            if(tch==7)
                t+="SRI LANKA";
            if(tch==8)
                t+="BANGLADESH";
            if(tch==9)
                t+="CANADA";
            if(tch==10)
                t+="NETHERLANDS";
            if(tch==11)
                t+="USA";
            if(tch==12)
                t+="KENYA";
            if(tch==13)
                t+="ENGLAND";
            if(tch==14)
                t+="ZIMBABWE";
            System.out.println(" YOUR TEAM IS "+t);
            randtch=(int)(Math.random()*14+1);
            if(randtch==1)
                t1+="INDIA";
            if(randtch==2)
                t1+="PAKISTAN";
            if(randtch==3)
                t1+="AUSTRALIA";
            if(randtch==4)
                t1+="NEW ZEALAND";
            if(randtch==5)
                t1+="WEST INDIES";
            if(randtch==6)
                t1+="SOUTH AFRICA";
            if(randtch==7)
                t1+="SRI LANKA";
            if(randtch==8)
                t1+="BANGLADESH";
            if(randtch==9)
                t1+="CANADA";
            if(randtch==10)
                t1+="NETHERLANDS";
            if(randtch==11)
                t1+="USA";
            if(randtch==12)
                t1+="KENYA";
            if(randtch==13)
                t1+="ENGLAND";
            if(randtch==14)
                t1+="ZIMBABWE";             
            if(t.equals(t1))
            {
                System.out.println(" YOUR OPPONENT TEAM IS "+t1);
                System.out.println(" BOTH TEAM CANNOT BE SAME\nPLEASE RE-ENTER YOUR CHOICE ");
                t="";
                t1="";
            }
            else
                System.out.println(" YOUR OPPONENT TEAM IS "+t1);
        }while(t.equals(t1));
        toss();
    }
    void toss(){
        do{ 
            System.out.println(" PRESS  1 FOR HEADS "+"\n\t2 FOR TAILS ");
            ch=sc.nextInt();
        }while(ch>2);
        randch=(int)(Math.random()*2+1);
        System.out.println(" TOSSING.....  ");
        for(int i=0;i<=999999999;i++){}
        if(randch==1)
            System.out.println("ITS HEADS ");
        else
            System.out.println("ITS TAILS ");
        if(ch==randch)     
            System.out.println(t+" WON THE TOSS ");
        else
            System.out.print(t1+" WON THE TOSS");
        batbowl();
    }
    void batbowl(){
        if(ch==randch){
            System.out.println(" DO YOU WANT TO BAT FIRST OR BOWL FIRST ");
            do{
                System.out.println(" PRESS  1 TO BAT "+"\n\t2 TO BOWL ");
                ch1=sc.nextInt();
            }while(ch1>2);
            if(ch1==1)
                System.out.println(t+" CHOSE TO BAT FIRST  ");
            else
                System.out.println(t+" CHOSE TO BOWL FIRST  ");            
        }
        else{
            randcomp=(int)(Math.random()*2+1);
            if(randcomp==1)
                System.out.println(" AND CHOSE TO BAT FIRST  ");
            else
                System.out.println(" AND CHOSE TO BOWL FIRST  ");
        }
        if(ch1==1||randcomp==2)
        {
            playuser();     
        }
        else if(ch1==2||randcomp==1)
        {
            playcomp();
        }
        else
            System.out.println();
    }
    void playuser()
    {        
        int over,run=0,randball=0,c=0,runsum=0,c1=0,c1ov=0,runover=0,play=0,runman=0,ovco=0,fall=-1;
        int player[]={1,2,3,4,5};
        int runs[];
        int fow[]=new int[5];
        int cor=-1;       
        runs=new int[5];
        System.out.println(" ENTER NUMBER OF OVERS (3/5/10)");
        over=sc.nextInt();
        System.out.println(" NUMBER OF OVERS\n "+over);
        System.out.println(" NUMBER OF WICKETS-->> 5  ");
        out:for(int i=1;i<=over;i++)
        {
            if((c1==5)||(over==c))
                break out;
            for(int j=1;j<=6;j++)
            {
                ovco++;
                System.out.println(" ENTER RUN( BETWEEN 1 TO 6 ) ");
                do{
                    run=sc.nextInt();
                    if(run>6)
                    {
                        System.out.println(" RUN MUST BE BETWEEN 1 TO 6  ");
                        System.out.println(" RE-ENTER RUN ");
                    }
                }while(run>6);
                System.out.print(" YOU SCORED-->> "+run);
                runover+=run;
                runsum+=run;
                runman+=run;
                System.out.print(" BALL-->>  ");
                randball=(int)(Math.random()*6+1);                
                System.out.println(randball);
                if(ovco==6)                
                    System.out.println(" OVERS:"+(c+1)+".0");
                else
                    System.out.println(" OVERS:"+c+"."+ovco);
                if(run==randball)
                {
                    runover-=run;
                    runsum-=run;
                    runman-=run;
                    fow[++fall]=runsum;
                    play++;
                    System.out.println(" PLAYER "+play+" IS OUT ");                   
                    c1++;      
                    c1ov++;
                    System.out.println(" "+runsum+" FOR "+c1);
                    runs[++cor]=runman;
                    runman=0;
                }  
                if((c1==5)||(over==c))
                    break out;
            }
            ovco=0;
            c++;
            if(c==1)
                System.out.print(" END OF "+c+"st OVER-");
            else if(c==2)
                System.out.print(" END OF "+c+"nd OVER-");
            else if(c==3)
                System.out.print(" END OF "+c+"rd OVER-");
            else 
                System.out.print(" END OF "+c+"th OVER-");
            System.out.print(" THIS OVER "+runover+" FOR "+c1ov+" WICKETS\n");
            runover=0;
            c1ov=0;
            System.out.println(" "+t+" "+runsum+" FOR "+c1);
        }
        System.out.println("\t\t"+t);
        System.out.println(" FALL OF WICKETS-->> ");
        for(int i=0;i<5;i++)
            System.out.print(fow[i]+"  ");
        System.out.println();
        System.out.println(" TOTAL RUN-->> "+runsum+" FOR "+c1+" WICKETS");
        System.out.println("\n"+t1+" REQUIRES "+(runsum+1)+" RUNS TO BEAT "+t);
        int ball=0,randrun=0,randovs=0,randrsum=0,cw=0,cwov=0,runman1=0;
        c=0;play=0;a=0;ovco=0;fall=-1;
        int player1[]={1,2,3,4,5};
        int runs1[];
        int fow1[]=new int[5];
        int cor1=-1;
        runs1=new int[5];
        System.out.println(" NUMBER OF OVERS  ");
        System.out.println(over);
        System.out.println(" NUMBER OF WICKETS-->> 5  ");
        out:for(int i=1;i<=over;i++)
        {
            for(int j=1;j<=6;j++)
            {
                ovco++;              
                System.out.println(" ENTER BALL( BETWEEN 1 TO 6 ) ");
                do{
                    ball=sc.nextInt();
                    if(ball>6)
                    {
                        System.out.println(" BALL MUST BE BETWEEN 1 TO 6  ");
                        System.out.println(" RE-ENTER BALL ");
                    }
                }while(ball>6);
                System.out.print(" BALL-->>  "+ball);                       
                System.out.print(" RUN-->>  ");
                randrun=(int)(Math.random()*6+1);
                randovs+=randrun;
                randrsum+=randrun;
                runman1+=randrun;
                System.out.println(randrun);
                if(ovco==6)                
                    System.out.println(" OVERS:"+(c+1)+".0");
                else
                    System.out.println(" OVERS:"+c+"."+ovco);
                if(randrun==ball)
                {
                    randovs-=randrun;
                    randrsum-=randrun;
                    runman1-=randrun;
                    fow1[++fall]=randrsum;
                    play++;                    
                    System.out.println(" PLAYER "+play+" IS OUT ");
                    cw++;   
                    cwov++;

                    System.out.println(" "+randrsum+" FOR "+cw);
                    runs1[++cor1]=runman1;
                    runman1=0;

                }  
                if((cw==5)||(over==c)||(randrsum>runsum))
                    break out;
            }
            ovco=0;
            c++;
            if(c==1)
                System.out.print(" END OF "+c+"st OVER-");
            else if(c==2)
                System.out.print(" END OF "+c+"nd OVER-");
            else if(c==3)
                System.out.print(" END OF "+c+"rd OVER-");
            else 
                System.out.print(" END OF "+c+"th OVER-");
            System.out.print(" THIS OVER "+randovs+" FOR "+cwov+" WICKETS\n");
            randovs=0;
            cwov=0;
            System.out.println(t1+" "+randrsum+" FOR "+cw);
        }           
        System.out.println("\t\t"+t1);
        System.out.println(" FALL OF WICKETS-->> ");
        for(int i=0;i<5;i++)
            System.out.print(fow1[i]+"  ");
        System.out.println();
        System.out.println(" TOTAL RUN-->> "+randrsum+" FOR "+cw+" WICKETS");
        if(randrsum>runsum)
        { 
            for(int i=0;i<=150;i++)
                System.out.print("*"); 
            System.out.println("\n\t\t\t\t\t <<<<GAME OVER>>>> ");
            System.out.println("\n YOU LOSE ");           
            System.out.println(t1+" HAS DEFEATED "+t+" BY "+(5-cw)+" WICKETS");
            for(int i=0;i<=150;i++)
                System.out.print("*");  
        }
        else if(randrsum<runsum)
        {
            for(int i=0;i<=150;i++)
                System.out.print("*");  
            System.out.println("\n ***CONGRATULATIONS*** ");
            System.out.println(t+" HAS DEFEATED "+t1+" BY "+(runsum-randrsum)+" RUNS");
            for(int i=0;i<=150;i++)
                System.out.print("*");  
        }
        else
            System.out.println();
        System.out.println("\n\n\t\t\t"+t+"\n");
        System.out.println("\t\tPLAYER\t\t\tRUN\n");
        for(int i=0;i<5;i++)
            System.out.println("\t\t"+player[i]+"\t\t\t"+runs[i]+"\n");
        System.out.println("\n\n\t\t\t"+t1+"\n");
        System.out.println("\t\tPLAYER\t\t\tRUN\n");
        for(int i=0;i<5;i++)
            System.out.println("\t\t"+player1[i]+"\t\t\t"+runs1[i]+"\n");
    }
    void playcomp(){
        int c=0,cw=0,cwov=0,play=0,ball=0,randrun=0,randovs=0,randrsum=0,overch=0,overand=0;
        int runman=0,ovco=0,fall=-1;
        int player[]={1,2,3,4,5};
        int runs[];
        int cor=-1;
        int fow1[]=new int[5];
        runs=new int[5];
        System.out.println(" NUMBER OF OVERS  ");
        overch=(int)(Math.random()*3+1);
        switch(overch){
            case 1:
            overand=3;
            break;
            case 2:
            overand=5;
            break;
            case 3:
            overand=10;
            break;
        }
        System.out.println(overand);
        System.out.println(" NUMBER OF WICKETS-->> 5  ");
        out:for(int i=1;i<=overand;i++)
        {
            for(int j=1;j<=6;j++)
            {
                ovco++;
                System.out.println(" ENTER BALL( BETWEEN 1 TO 6 ) ");
                do{
                    ball=sc.nextInt();
                    if(ball>6)
                    {
                        System.out.println(" BALL MUST BE BETWEEN 1 TO 6  ");
                        System.out.println(" RE-ENTER BALL ");
                    }
                }while(ball>6);
                System.out.print(" BALL-->>  "+ball);                       
                System.out.print(" RUN-->>  ");
                randrun=(int)(Math.random()*6+1);
                randovs+=randrun;
                randrsum+=randrun;
                runman+=randrun;
                System.out.println(randrun);
                if(ovco==6)                
                    System.out.println(" OVERS:"+(c+1)+".0");
                else
                    System.out.println(" OVERS:"+c+"."+ovco);
                if(randrun==ball)
                {
                    randovs-=randrun;
                    randrsum-=randrun;
                    runman-=randrun;
                    fow1[++fall]=randrsum;
                    play++;                    
                    System.out.println(" PLAYER "+play+" IS OUT ");
                    cw++;     
                    cwov++;
                    System.out.println(" "+randrsum+" FOR "+cw);
                    runs[++cor]=runman;
                    runman=0;
                } 
                if((cw==5)||(overand==c))
                    break out;
            }
            ovco=0;
            c++;
            if(c==1)
                System.out.print(" END OF "+c+"st OVER-");
            else if(c==2)
                System.out.print(" END OF "+c+"nd OVER-");
            else if(c==3)
                System.out.print(" END OF "+c+"rd OVER-");
            else 
                System.out.print(" END OF "+c+"th OVER-");
            System.out.print(" THIS OVER "+randovs+" FOR "+cwov+" WICKETS\n");
            randovs=0;
            cwov=0;
            System.out.println(t1+" "+randrsum+" FOR "+cw);
        }
        System.out.println("\t\t"+t1);
        System.out.println(" FALL OF WICKETS-->> ");
        for(int i=0;i<5;i++)
            System.out.print(fow1[i]+"  ");
        System.out.println();
        System.out.println(" TOTAL RUN-->> "+randrsum+" FOR "+cw+" WICKETS");
        System.out.println("\n"+t+" REQUIRES "+(randrsum+1)+" RUNS TO BEAT "+t1);
        int over,run=0,randball=0,runsum=0,runover=0,c1=0,c1ov=0,runman1=0;
        c=0;play=0;a=0;ovco=0;fall=-1;
        int player1[]={1,2,3,4,5};
        int runs1[];
        int cor1=-1;
        int fow[]=new int[5];
        runs1=new int[5];        
        System.out.println(" NUMBER OF OVERS  ");
        over=overand;      
        System.out.println(over);
        System.out.println(" NUMBER OF WICKETS-->> 5  ");
        out:for(int i=1;i<=over;i++)
        {
            if((c1==5)||(over==c))
                break out;
            for(int j=1;j<=6;j++)
            {
                ovco++;
                System.out.println(" ENTER RUN( BETWEEN 1 TO 6 ) ");
                do{
                    run=sc.nextInt();
                    if(run>6)
                    {
                        System.out.println(" RUN MUST BE BETWEEN 1 TO 6  ");
                        System.out.println(" RE-ENTER RUN ");
                    }
                }while(run>6);
                System.out.print(" YOU SCORED-->> "+run);
                runover+=run;
                runsum+=run;
                runman1+=run;
                System.out.print(" BALL-->>  ");
                randball=(int)(Math.random()*6+1);
                System.out.println(randball);
                if(ovco==6)                
                    System.out.println(" OVERS:"+(c+1)+".0");
                else
                    System.out.println(" OVERS:"+c+"."+ovco);
                if(run==randball)
                {
                    runover-=run;
                    runsum-=run;
                    runman1-=run;
                    fow[++fall]=runsum;
                    play++;                    
                    System.out.println(" PLAYER "+play+" IS OUT ");
                    c1++;
                    c1ov++;
                    System.out.println(" "+runsum+" FOR "+c1);
                    runs1[++cor1]=runman1;
                    runman1=0;
                }  
                if((c1==5)||(over==c)||(randrsum<runsum))
                    break out;
            }
            ovco=0;
            c++;
            if(c==1)
                System.out.print(" END OF "+c+"st OVER-");
            else if(c==2)
                System.out.print(" END OF "+c+"nd OVER-");
            else if(c==3)
                System.out.print(" END OF "+c+"rd OVER-");
            else 
                System.out.print(" END OF "+c+"th OVER-");
            System.out.print(" THIS OVER "+runover+" FOR "+c1ov+" WICKETS\n");
            runover=0;
            c1ov=0;
            System.out.println(t+" "+runsum+" FOR "+c1);
        }
        System.out.println("\t\t"+t);
        System.out.println(" FALL OF WICKETS-->> ");
        for(int i=0;i<5;i++)
            System.out.print(fow[i]+"  ");
        System.out.println();
        System.out.println(" TOTAL RUN-->> "+runsum+" FOR "+c1+" WICKETS");
        if(randrsum<runsum)
        {
            for(int i=0;i<=150;i++)
                System.out.print("*");   
            System.out.println("\n ***CONGRATULATIONS*** ");           
            System.out.println(t+" HAS DEFEATED "+t1+" BY "+(5-c1)+" WICKETS");
            for(int i=0;i<=150;i++)
                System.out.print("*");  
        }
        else if(randrsum>runsum)
        {
            for(int i=0;i<=150;i++)
                System.out.print("*");  
            System.out.println("\n\t\t\t\t\t <<<<GAME OVER>>>> ");
            System.out.println("\n YOU LOSE ");
            System.out.println(t1+" HAS DEFEATED "+t+" BY "+(randrsum-runsum)+" RUNS");
            for(int i=0;i<=150;i++)
                System.out.print("*");  
        }
        else
            System.out.println();        
        System.out.println("\n\n\t\t\t"+t+"\n");
        System.out.println("\t\tPLAYER\t\t\tRUN\n");
        for(int i=0;i<5;i++)
            System.out.println("\t\t"+player1[i]+"\t\t\t"+runs1[i]+"\n");
        System.out.println("\n\n\t\t\t"+t1+"\n");
        System.out.println("\t\tPLAYER\t\t\tRUN\n");
        for(int i=0;i<5;i++)
            System.out.println("\t\t"+player[i]+"\t\t\t"+runs[i]+"\n");
    }
    void teamIPL(){         
        System.out.println(" \nTHERE ARE 8 STATES IN THE LEAGUE ");       
        do{
            do{
                for(int i=0;i<=150;i++)
                    System.out.print("-");    
                System.out.println(" \n\tTEAMS-->>");                  
                System.out.println();   
                System.out.println(" 1.KOLKATA KNIGHT RIDERS\t2.DELHI DAREDEVILS ");
                System.out.println(" 3.MUMBAI INDIANS\t\t4.CHENNAI SUPER KINGS ");
                System.out.println(" 5.ROYAL CHALLENGERS BANGALORE\t6.RAJASTHAN ROYALS ");
                System.out.println(" 7.KINGS XI PUNJAB\t\t8.SUNRISERS HYDERABAD ");                           
                for(int i=0;i<=150;i++)
                    System.out.print("-");  
                System.out.println(" \nCHOOSE YOUR TEAM ");
                tch=sc.nextInt();
            }while(tch>8);
            if(tch==1)
                t+="KOLKATA KNIGHT RIDERS";
            if(tch==2)
                t+="DELHI DAREDEVILS";
            if(tch==3)
                t+="MUMBAI INDIANS";
            if(tch==4)
                t+="CHENNAI SUPER KINGS";
            if(tch==5)
                t+="ROYAL CHALLENGERS BANGALORE";
            if(tch==6)
                t+="RAJASTHAN ROYALS";
            if(tch==7)
                t+="KINGS XI PUNJAB";
            if(tch==8)
                t+="SUNRISERS HYDERABAD";           
            System.out.println(" YOUR TEAM IS "+t);
            randtch=(int)(Math.random()*8+1);
            if(randtch==1)
                t1+="KOLKATA KNIGHT RIDERS";
            if(randtch==2)
                t+="DELHI DAREDEVILS";
            if(randtch==3)
                t1+="MUMBAI INDIANS";
            if(randtch==4)
                t1+="CHENNAI SUPER KINGS";
            if(randtch==5)
                t1+="ROYAL CHALLENGERS BANGALORE";
            if(randtch==6)
                t1+="RAJASTHAN ROYALS";
            if(randtch==7)
                t1+="KINGS XI PUNJAB";
            if(randtch==8)
                t1+="SUNRISERS HYDERABAD";           
            if(t.equals(t1))
            {
                System.out.println(" YOUR OPPONENT TEAM IS "+t1);
                System.out.println(" BOTH TEAM CANNOT BE SAME\nPLEASE RE-ENTER YOUR CHOICE ");
                t="";
                t1="";
            }
            else
                System.out.println(" YOUR OPPONENT TEAM IS "+t1);
        }while(t.equals(t1));
        toss();
    }
}
public class HAND_CRICKET
{
    public static void main(String []args)throws IOException
    {
        Install ob = new Install();
        int gamech;
        Scanner sc=new Scanner(System.in);
        String cont="";
        System.out.println("PRESS 1 TO INSTALL HAND CRICKET GAME. PRESS ANYTHING ELSE TO TERMINATE");
        int b = sc.nextInt();
        if(b==1)
          ob.show();
        else
          System.exit(0);
        System.out.println("PRESS 1 TO PLAY. PRESS 2 TO EXIT.");
        int k = sc.nextInt();
        if(k==2)
          System.exit(0);
        do{
            System.out.println("\t\t\t\t\t~~~~WELCOME TO THE WORLD OF HAND-CRICKET~~~~\n ");
            do{
                System.out.println(" PRESS 1 FOR:  ICC WORLD CRICKET CHAMPIONSHIP ");
                System.out.println(" PRESS 2 FOR:  INDIAN PREMIER LEAGUE(IPL) ");
                System.out.println(" PRESS 3 FOR:  TERMINATING ");
                gamech=sc.nextInt();
                if(gamech>3)
                    System.out.println(" WRONG INPUT "+" \nRE-ENTER CHOICE ");
            }while(gamech>3);
            switch(gamech)
            {
                case 1: for(int i=0;i<=180;i++)
                          System.out.print("*");        
                       System.out.println("\n\t\t\t\t\t\tICC WORLD CRICKET CHAMPIONSHIP\n ");
                        for(int i=0;i<=180;i++)
                          System.out.print("*");  
                new cricket().team();
                break;
                case 2: for(int i=0;i<=150;i++)
                           System.out.print("*");        
                        System.out.println("\n\t\t\t INDIAN PREMIER LEAGUE\n ");
                        for(int i=0;i<=150;i++)
                          System.out.print("*");  
                        new cricket().teamIPL();
                        break;
                case 3:System.out.println("\t TERMINATING.....\n ");
                       System.exit(0);
                       break;
            }
            System.out.println("\nWANT TO PLAY AGAIN? ");
            System.out.println("TO PLAY PRESS ANY KEY AND TO EXIT PRESS 'E' ");
            cont=sc.next();
        }while((cont.equalsIgnoreCase("E"))== false);     
    }
}