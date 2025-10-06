import java.util.ArrayList;
import java.util.Scanner;
public class Amma{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two numbers:");
        int a=sc.nextInt();
        String b=sc.next();
        ArrayList<Object> al=new ArrayList<>();
        al.add(a);
        al.add(b);
        al.add('A');
        System.out.println(al);
          
    }
}