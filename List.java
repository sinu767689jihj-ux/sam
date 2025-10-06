import java.util.*;
class List{
    public static void main(String[] args)
    {
        int flag=0;
        ArrayList<Integer> al=new ArrayList<>();
        al.add(12);
        al.add(13);
        al.add(14);
        al.add(15);
        Iterator<Integer> v=al.iterator();
        while(v.hasNext())
        {
            if(v.next()==12)
            {
                flag++;
                break;
            }
        }
        if(flag==1)
        {
            System.out.println("Given element is found in List:");
        }else{
            System.out.println("Given element is not found in List:");
        }
        if(al.contains(17))
        {
            System.out.println("Given element is found in list:");
        }else{
            System.out.println("Given element is not found in list:");
        }
    }
}