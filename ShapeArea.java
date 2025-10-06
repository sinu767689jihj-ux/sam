import java.util.Scanner;
class House
{
    House(float length,float width,float height,float area)
    {
        System.out.println("Site of the shape");
        System.out.println("Length:"+length+"ft");
        System.out.println("Width:"+width+"ft");
        System.out.println("Height:"+height+"ft");
        System.out.println("Area:"+area+"ft");
    }
    void area(float length,float width)
    {
        System.out.println("Area of the Hall is:"+(length*width)+"ft");
    }
}
class BadRoom extends House
{
    BadRoom(float length,float width,float height,float area)
    {
        super(length,width,height,area);
    }
    void area(float length,float width)
    {
        System.out.println("Area of the BadRoom is:"+(length*width)+"ft");
    }
}
class Kitchen extends House{
    Kitchen(float length,float width,float height,float area)
    {
        super(length,width,height,area);
    }
    void area(int length,int width)
    {
        System.out.println("Area of the Kitchen is:"+(length*width)+"ft");
    }
}
class BathRoom extends House{
    BathRoom(float length,float width,float height,float area)
    {
        super(length,width,height,area);
    }
    void area(float length,float width)
    {
        System.out.println("Area of the BathRoom is:"+(length*width)+"ft");
    }
}
public class ShapeArea
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Length of the House:");
        float length=sc.nextFloat();
        System.out.println("Enter the width of the House:");
        float width=sc.nextFloat();
        System.out.println("Enter the heigth of the House:");
        float height=sc.nextFloat();
        System.out.println("Enter the area of the House:");
        float area=sc.nextFloat();
        BadRoom b=new BadRoom(length, width, height, area);
        b.area(length,width);
        Kitchen k=new Kitchen(length,width,height,area);
        k.area(length,width);
        BathRoom br=new BathRoom(length,width,height,area);
        br.area(length,width);
    }
}