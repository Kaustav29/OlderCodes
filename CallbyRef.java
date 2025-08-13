class CallbyRef
 {
  void sum(int k[])
    {
     for(int i = 0;i<k.length;i++)
       k[i]=k[i]+2;
     for(int i = 0;i<k.length;i++)
       System.out.println(k[i]);
    }
  
  
  public static void main(String args[])
    {
      int x[] = {1,2,3,4,5};
      for(int i = 0;i<x.length;i++)
         System.out.println(x[i]);
      CallbyRef ob = new CallbyRef();
      ob.sum(x);
      for(int i = 0;i<x.length;i++)
         System.out.print(x[i]);
     }
  }   
           