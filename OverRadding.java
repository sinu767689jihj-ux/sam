import java.util.Scanner;
class Vehicles
{
    void run(String name,float speed,int rating)// this is invoke
    {
        System.out.println("vehicle name:"+name);
        System.out.println("Speed"+speed);
        System.out.println("Rating:"+rating);
    }
}

class Cars extends Vehicles
{
    // @OverrideFord
    void run(String name,float speed,int rating)
    {
        System.out.println("Car name:"+name);
        System.out.println("Speed:"+speed);
        System.out.println("Rating:"+rating);
    }
}
public class OverRadding
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter vehicle name:");
        String name=sc.next();
        System.out.println("Enter vehicle spped:");
        float speed=sc.nextFloat();
        System.out.println("Enter the rating of the vehicle:");
        int rating=sc.nextInt();
        Cars c=new Cars();
        c.run(name,speed,rating);
    }
}