import java.util.ArrayList;
public class ArrayListDemo{
    public static void main(String[] args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(100);
        al.add(101);
        al.add(102);
        System.out.println("Before Insertion:"+al);
        al.add(1,104);
        System.out.println("After Insertion:"+al);
        System.out.println("Removing element:"+al.remove(0));
        System.out.println("After Removing index:"+al);
        System.out.println("Size of the Arraylist:"+al.size());
        System.out.println("ArrayList is Empty or Not:"+al.isEmpty());
        System.out.println(al.get(2));
        System.out.println(al.contains(101));
        System.out.println("ArrayList Is Empty or Not:"+al.isEmpty());
        System.out.println(al.getClass());
        System.out.println(al.hashCode());
        al.set(1,105);
        System.out.println(al);
        System.out.println(al.hashCode());
        al.clear();
        System.out.println(al); 
    }
}