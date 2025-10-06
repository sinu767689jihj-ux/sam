abstract class Shape
{
    abstract double area();
}
class Circle extends Shape{
    double radius;
    Circle(double radius)
    {
        this.radius=radius;
    }
    //@Override
    double area()
    {
        return Math.PI*radius*radius;//Area of the circle
    }
}
class Rectangle extends Shape{
    double width,height;
    Rectangle(double width,double height)
    {
        this.width=width;
        this.height=height;
    }
    double area()
    {
        return width*height;
    }
}
class AbstractTest
{
    public static void main(String[] args)
    {
        Shape circle=new Circle(5.0);//upcasting
        Shape rectangle=new Rectangle(4.0,6.0);
        System.out.println("Area of the circle:"+circle.area());
        System.out.println("Area of the rectangle:"+rectangle.area());
    }
}