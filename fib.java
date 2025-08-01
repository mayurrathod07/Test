import java.util.*;
public class fib
{
    public static void main(String args[])
    {
    

        fib obj = new fib();
        obj.fibo();
          }


    void fibo()
    {
        int a=0, b=1;
        int c=0;
        int term=8;
        System.out.println("Fibonacci series : ");
        for(int i=1;i<=term;i++)
        {
            System.out.print(a+" ");
            c = a+b;
            a = b;
            b = c;

           
        }
    }
}