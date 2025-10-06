import java.util.ArrayList;
public class Priya {
    public static void main(String[] args)
    {
        ArrayList<Character> al=new ArrayList<>();
        al.add('a');
        al.add('B');
        al.add('2');
        al.add('&');//character has 0-9,A-Z,a-z,special characters
        System.out.println(al);
        System.out.println(al.size());
        al.remove(2);
        al.add(3,'@');
        System.out.println(al);
        System.out.println(al.get(2));
        System.out.println(al.contains('@'));
        System.out.println(al.isEmpty());
        al.clear();
        System.out.println(al);
        System.out.println(al.isEmpty());
        System.out.println(al.size());

    }
}
