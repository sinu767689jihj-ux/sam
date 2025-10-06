
import java.util.Scanner;
class A
{
    int a;
    int b;
    {
    System.out.println("Magam.venkata srinuvasulu:");
    }
    A()
    {
        System.out.println(".");
    }
    A(int a)
    {
        this();
        System.out.println(a);
    }
    A(int a,int b)
    {
        this(a);
        this.a=a;
        this .b=b;
        System.out.println(a+b);
    }
    void display()
    {
        System.out.println("Magam.Sumalatha:");
    }
}
public class This{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the a and b values:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        A obj=new A(a,b);
        obj.display();
    }
}