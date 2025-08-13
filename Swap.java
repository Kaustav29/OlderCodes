class Swap
{
   void main (int a,int b)
    {
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println ("the value of a is" + a);
        System.out.println ("the value of b is" + b);
    }
}