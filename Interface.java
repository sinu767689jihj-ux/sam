interface Father
{
    double PROPERTY=1000;
    double HEIGHT=5.6;
}
interface Mother
{
    double PROPERTY=3000;
    double HEIGHT=5.4;
}
class Myclass implements Father,Mother{
    void show()
    {
        System.out.println("Total Property:"+(Father.PROPERTY+Mother.PROPERTY));
        System.out.println("Total Height:"+(Father.HEIGHT+Mother.HEIGHT)/2);
    }
}
class Interface{
    public static void main(String[] args)
    {
        Myclass ob1=new Myclass();
        ob1.show();
    }
}