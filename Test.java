class Main {
    Main(int a,int b)
    {
        System.out.println(a+b);
    }
    Main(int a,int b,int c)
    {
        this(a,b);
        System.out.println(a+b+c);
    }
}
class Test
{
    public static void main(String[] args)
    {
        Main ob=new Main(10,20,30);
    }
}
