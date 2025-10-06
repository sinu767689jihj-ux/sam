import java.util.ArrayList;
public class Raja{
 public static void main(String[] args)
 {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        for(int i=0;i<al.size();i++)
        {
            System.out.println(al.get(i));
        }
        al.set(0,100);
        System.out.println(al);
        ArrayList<Integer> list=new ArrayList<>();
        list.addAll(al);
        System.out.println(list);
        list.addAll(1,al);
        System.out.println(list);
        System.out.println(list.size());
        al.addAll(5,list);
        System.out.println(al.size());
        System.out.println(al);
 }
}