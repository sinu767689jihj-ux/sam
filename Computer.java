import java.util.ArrayList;
class Main{
    void display()
    {
        System.out.println("Defualt Parameter:");
    }
}
class Computer{
    public static void main(String[] args)
    {        
        ArrayList<Main> al=new ArrayList<>();
        Main s=new Main();
        s.display();
        al.add(s);
        System.out.println(al);
    }
}