import java.util.Scanner;
class Voting
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter person age");
        int age=sc.nextInt();
        if(age>=18)
        System.out.println("person is eligible for voting");
        else
        System.out.println("person is not eligible for voting");
    }
}