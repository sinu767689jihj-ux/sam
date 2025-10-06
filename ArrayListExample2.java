import java.util.ArrayList;

public class ArrayListExample2 {
    public static void main(String[] args) {
        ArrayList<ObjectDemo> al = new ArrayList<>(); // Java's ArrayList

        al.add(123);
        al.add("Srinu");
        al.add(45.45);
        al.add(true);

        System.out.println(al);
    }
}
