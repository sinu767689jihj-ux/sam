import java.util.ArrayList;
public class ArrayListExample {
    public static void main(String[] args)
    {
        ArrayList<ObjectDemo> al=new ArrayList<>();
        al.add(123);
        al.add("Srinu");
        al.add(45.45);
        al.add(true);
        System.out.println(al);
        al.add("raja");
        System.out.println(al);
        al.remove(2);
        System.out.println(al);
        System.out.println(al.size());
        System.out.println(al.get(2));
        al.set(2,"Magam");
        System.out.println(al);
        al.add(2,"Venkata");
        System.out.println(al);
        System.out.println(al.contains("Srinu"));
        System.out.println(al.isEmpty());
        al.clear();
        System.out.println(al);
        System.out.println(al.isEmpty());
        System.out.println(al.size());
        al.add("Raja");
        System.out.println(al);
    }
}
