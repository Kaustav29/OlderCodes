//Creating Rotating Passcode
import java.io.*;
import java.util.*;
class RotaCode
{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private String n;
    private String pass;
    void StoreData()throws IOException
    {
        System.out.println("ENTER NAME");
        n = br.readLine();String pass2;
        do{
            System.out.println("ENTER DESIRED 8 character PASSWORD");
            pass = br.readLine();
            System.out.println("RE-ENTER PASSWORD");
            pass2 = br.readLine();
        }while(pass2 != pass);
        FileWriter fw = new FileWriter("INFO.txt");
        BufferedWriter bw = new BufferedWriter(fw);
        PrintWriter pw = new PrintWriter(bw);
        System.out.println("ENTER PERSONAL INFORMATION");
        System.out.println("ENTER CREDIT CARD NUMBER");
        pw.println(Long.parseLong(br.readLine()));
        System.out.println("ENTER AADHAR NUMBER");
        pw.println(Long.parseLong(br.readLine()));
        System.out.println("ENTER EMAIL PASSWORD");
        pw.println(br.readLine());
        pw.close();
        bw.close();
        fw.close();
        System.out.println("THANK YOU FOR STORING YOUR VALUABLE DETAILS. IT WILL BE SECURELY MAINTAINED");
    }
    void AccessDetails()throws IOException
    {
      System.out.println("ENTER PASSWORD");
      String pass2 = br.readLine();
      int i = 0;
      do{
        if(pass.equals(pass2))
        {
          showDetails();
          break;
        }
         else
         {
          i++;
          System.out.println("WRONG PASSWORD. "+i+" ATTEMPT/S LEFT");
         }
      }while(i<=3);
      if(i == 4)
      {
        System.out.println("PASSWORD HAS BEEN CHANGED");
        pass = pass.concat("11323");
      }
    }
    void showDetails()throws IOException
    {
       FileReader fr = new FileReader("INFO.txt");
       BufferedReader br2 = new BufferedReader(fr);
       System.out.println("CREDIT CARD NUMBER: "+br2.readLine());
       System.out.println("AADHAR NUMBER: "+br2.readLine());
       System.out.println("EMAIL PASSWORD: "+br2.readLine());
       br2.close();
       fr.close();
    }
}