import java.util.Scanner;
class A
{
int a,b;
{
System.out.println("PAIREDDYPALEM");
}
A()
{
System.out.println("MAGAM.VENKATA SRINUVASULU:");
}
A(int a)
{
    this();
System.out.println(a);
System.out.println("MAGAM.SUMALATHA:");
}
A(int a,int b)
{
    this(a);
    this.a=a;
    this.b=b;
System.out.println("RAJAREDDY:");
}
 void add()
{
int c=a+b;
System.out.println("Sum of the two numbers:"+c);
}
}
public class Instance
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the two numbers:");
int a=sc.nextInt();
int b=sc.nextInt();
A s=new A(a,b);
s.add();
}
}