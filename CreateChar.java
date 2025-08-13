class CreateChar
  {
   void Display(int l, int u)
     {
          for(int i = l ; i<= u ; i++)
           {
             char c = (char)i;
             System.out.print(c+"  ");
              if(i%50==0)
                System.out.println();
           }
          System.out.println();
          System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
      }
  }   