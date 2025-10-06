import java.util.ArrayList;
public class ReddyPalem{
    public static void main(String[] args)
    {
        ArrayList<String> al=new ArrayList<>();
        ArrayList<String> list=new ArrayList<>();
        al.add("Reddy");
        al.add("Palem");
        al.add(0,"Pai");
        System.out.println(al);
        System.out.println(al.size());
        al.set(2,"Magam");//replace the index value Using set Method
        System.out.println(al);
        list.addAll(al);
        System.out.println(list);
        list.addAll(2,al);
        System.out.println(list);
        al.addAll(1,list);
        System.out.println(al);
        al.add(2,"srinuvasulu");
        System.out.println(al);
    }
} 
