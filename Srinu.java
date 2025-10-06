import java.util.Scanner;
class A
{
    {
        System.out.println("PAIREDDYPALEM");
    }
    A()
    {
        System.out.println("MAGAM.VENAKTA SRINUVASULU:");
    }
    A(int a)
    {
        System.out.println("MAGAM.SUMALATHA:");
    }
    A(int a,int b)
    {
        System.out.println("RAJAREDDY:");
    }
}
public class Srinu{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two values:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        A obj=new A(a,b);
    }
}