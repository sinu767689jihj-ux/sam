import java.util.Scanner;
class A
{
    A()
    {
        System.out.println("MAGAM.VENKATA SRINUVASULU:");
    }
    void add(int a,int b)
    {
        System.out.println("Sum of the two numbers:"+(a+b));
    }
}
class B extends A
{
    B()
    {
        System.out.println("MAGAM.SUMSLATHA:");
    }
    void sub(int a,int b)
    {
        System.out.println("Substraction of two numbers:"+(a-b));
    }
}
class C extends B
{
    C()
    {
        System.out.println("RAJAREDDY:");
    }
    void multiply(int a,int b)
    {
        System.out.println("Multiplication of two numbers:"+(a*b));
    }
}
public class Multilevel
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        C obj=new C(); // Use class C to access all methods
        obj.add(a,b);
        obj.sub(a,b);
        obj.multiply(a,b);
        sc.close();
    }
}
