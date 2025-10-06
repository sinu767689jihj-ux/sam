import java.util.HashSet;
public class HashCodeDemo{
    public static void main(String[] args)
    {
        HashSet<Object> al=new HashSet<>();
        al.add(100);
        al.add("Srinumagam");
        al.add(45.45);
        al.add(true);
        System.out.println(al);
        al.add(100);
        System.out.println(al.size());
        System.out.println(al.getClass());
        System.out.println(al.hashCode());
    }
}