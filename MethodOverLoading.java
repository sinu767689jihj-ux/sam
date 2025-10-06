import java.util.Scanner;
class Test
{
    void sum(int a,int b)
    {
        System.out.println("Sum of the two integers"+(a+b));
    }
    void sum(int a,int b,int c)
    {
        System.out.println("Sum of the Three integers"+(a+b+c));
    }
    void sum(double a,double b)
    {
        System.out.println("Sum of the two doubles:"+(a+b));
    }
    void sum(double a,int b)
    {
        System.out.println("Sum of one integer and one double:"+(a+b));
    }
}
public class MethodOverLoading
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a value:");
        int a=sc.nextInt();
        System.out.println("Enter b value:");
        int b=sc.nextInt();
        System.out.println("Enter E value:");
        int e=sc.nextInt();
        System.out.println("Enter c value:");
        double c=sc.nextDouble();
        System.out.println("Enter d value:");
        double d=sc.nextDouble();
        ArrayListDemo t=new ArrayListDemo();
        t.sum(a,b);
        t.sum(a,b,e);
        t.sum(c,d);
        t.sum(c,a);
    }
}