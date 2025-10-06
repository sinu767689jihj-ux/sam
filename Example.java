import java.util.ArrayList;
public class Example{
    int a,b;
    Example(int a,int b)
    {
        this.a=a;
        this.b=b;
    }
    void display()
    {
        System.out.println(a+b);
    }
    public static void main(String[] args)
    {
        Example obj=new Example(10,20);
        obj.display();
        ArrayList<Object> al=new ArrayList<>();
        al.add(obj);
        System.out.println(al);
        al.add(123);
        System.out.println(al);    
    }
}