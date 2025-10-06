import java.util.*;
interface Mamatha
{
    void display();
}
public class Mom{
    public static void main(String[] args)
    {
        Mamatha m=()->{
            int i;
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int[] arr=new int[n];
            for(i=0;i<arr.length;i++)
            {
                arr[i]=sc.nextInt();
            }
            System.out.println("Display:");
            for(i=0;i<arr.length;i++)
            {
                System.out.println("\t"+arr[i]);
            }
        };
        m.display();
    }
}