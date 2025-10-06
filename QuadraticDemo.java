import java.util.Scanner;
public class QuadraticDemo
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the coefficients of the Quadratic equation(a,b,c):");
        double r1,r2;
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        double d=(b*b-4*a*c);
        if(d>0)
        {
            r1=(-b+Math.sqrt(d))/(2*a);
            r2=(-b-Math.sqrt(d))/(2*a);
            System.out.println("Roots are real and different:");
            System.out.println("Root:"+r1);
            System.out.println("Root:"+r2);
        }
        else if(d==0)
        {
            r1=r2=(-b)/(2*a);
            System.out.println("Roots are same:");
            System.out.println("Roots"+r1);
        }
        else{
            System.out.println("Roots are complex:");
        }
    }
}