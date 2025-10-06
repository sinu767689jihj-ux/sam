import java.util.Scanner;
class S
{
    void srinu(int a[],int n,int key)
    {
        int mid,low=0,high=a.length-1;
        while(low<=high)
        {
            mid=low+(high-low)/2;
            if(a[mid]==key)
            {
                System.out.println("Given element is Found:");
                return;
            }
            else if(key>a[mid])
            {
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println("Given element is Not Found:");
    }
}
public class BinarySearch
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.println("Enter the elements into array:");
        int i;
        for(i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the searching element:");
        int key=sc.nextInt();
        S s=new S();
        s.srinu(a,n,key);
    }
}