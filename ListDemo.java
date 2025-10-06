import java.util.*;
public class ListDemo {
    public static void main(String[] args)
    {
        ArrayList<String> al=new ArrayList<>();
        al.add("Srinumagam");
        al.add("Java");
        al.add("Programming");
        System.out.println(al);
        al.add("Language");
        ListIterator<String> itr=al.listIterator(al.size());
        while(itr.hasPrevious()){
            System.out.print(itr.previous()+"\t");
        }
        al.add("Welcome");//new element will be added at the end of the list
        System.out.println("\n"+al);
        itr.add("Hello");//new element will be added before the cursar position
        System.out.println(al);
        
        
    }
}
