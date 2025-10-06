import java.util.Scanner;
class B
{
    void srinu(int a[],int n)
    {
        int i;
        int j;
        int temp;
        for(i=0;i<a.length;i++)
        {
            for(j=0;j<a.length-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println("Sorted order:");
        for(i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }
}
public class Bubble
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements into array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter the elements into array:");
        int i;
        for(i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        B b=new B();
        b.srinu(a,n);
    }
}