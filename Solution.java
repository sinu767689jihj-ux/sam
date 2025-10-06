import java.util.Scanner;
class Solution{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements into array:");
        int i;
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int temp;
        System.out.println("Largest number in the list:");
        for(i=0;i<n;i++)
        {
            if(a[i]>a[j+1])
            {
                temp=a[i+1];
            }
        }
        System.out.println(temp);
    }
}