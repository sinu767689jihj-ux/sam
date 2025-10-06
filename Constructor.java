package Srinumagam;
import java.util.Scanner;
class A
{
    {
        System.out.println("This is a non ststic block:");
    }
    A(int a,int b)
    {
        int c=a+b;
        System.out.println("Sum of the two numbers:"+c);
    }
    void display()
    {
            System.out.println("Magam.venkata srinumagam:");
    }
    static void multi(int a,int b)
    {
        System.out.println("multiplication of two numbers:"+(a*b));
    }

}
public class Constructor
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        A obj=new A(a,b);
        obj.display();
    }
}