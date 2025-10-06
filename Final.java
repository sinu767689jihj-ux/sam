 final class Base{
    final int n=10;       
     void display()
        {
            System.out.println(n);
        }
}
class Final{
    public static void main(String[] args)
    {
        Base c=new Base();
        c.display();
    }
}