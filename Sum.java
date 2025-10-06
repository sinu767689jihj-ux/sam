import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class Sum
{
    public static void main(String[] args)throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("enter a");
        int a=Integer.parseInt(br.readLine());
        System.out.println("enter b");
        int b=Integer.parseInt(br.readLine());
        System.out.println("sum of two no is"+(a+b));
    }
} 
