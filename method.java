import java.util.Scanner;
public class method{


    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two number ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c;

        
        method.add(a,b);
      
    }

    public static void add(int a, int b)
        {
             int c = a+b;
            System.out.println(c);
        }
}