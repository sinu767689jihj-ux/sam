import java.util.ArrayList;
class ListTest{
    public static void main(String[] args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();
        al.add(20);
        System.out.println(al);
        al.add(45);
        al.add(56);
        al.add(30);
        System.out.println(al);
        System.out.println(al.hashCode());
        System.out.println(al.size());
        list.addAll(al);
        list.add(35);
        System.out.println(list);
        System.out.println(list.hashCode());
        list.addAll(2,al);
        System.out.println(list);
        list.set(5,200);
        System.out.println(list);
        al.addAll(list);
        System.out.println(al);
        System.out.println(al.size());
    }
}