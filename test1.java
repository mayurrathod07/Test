import java.util.Scanner;
public class test1{
    public static void main(String args[])
    {
       /* //mayur
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a string ");
        String inp = sc.nextLine();

        int count = 0;

        for(int i=0 ; i< inp.length();i++)
        {
            char ch = inp.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                count++;
            }
        }

        System.out.println("Number of ovell in the string are "+count);*/


        int a=0,b=1,c=0;
        int item = 8;
    System.out.print("Series is ");
        for(int i=1;i<=item;i++)
        {
            System.out.print(a+ " ");
            c = a+b;
            a=b;
            b=c;
        }
    }
}