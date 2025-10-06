import java.util.*;
interface Sorting
{
    void display();
}
public class Sister{
    public static void main(String[] args)
    {
        Sorting s=()->
        {
            int i,temp=0,j;
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the size of the elements:");
            int n=sc.nextInt();
            System.out.println("Enter the elements into array");
            int[] arr=new int[n];
            for(i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }
            System.out.print("\t Before Sorting...\n");
            for(i=0;i<arr.length;i++)
            {
                System.out.print("\t"+arr[i]);
            }
            System.out.println("\t After Sorting...\n");
            for(i=0;i<arr.length;i++)
            {
                for(j=0;j<arr.length-i-1;j++)
                {
                    if(arr[j]>arr[j+1])
                    {
                        temp=arr[j];
                        arr[j]=arr[j+1];
                        arr[j+1]=temp;
                    }
                }
            }
            for(i=0;i<arr.length;i++)
            {
                System.out.println("\t"+arr[i]);
            }
        };
        s.display();
    }
}

