public class StringPool1 {
    StringPool1(String a,String b,String c)
    {
        if(a==b)
        {
            System.out.println("same address:");
        }
        if(a.equals(b))
        {
            System.out.println("Same Content:");
        }
        if(b.equalsIgnoreCase(c))
        {
            System.out.println("Same content:");
        }
        if(c.equalsIgnoreCase(a))
        {
            System.out.println("Same Content:");
        }
    }
    public static void main(String[] args)
    {
        StringPool1 p=new StringPool1("srinu","raja","Raja");
    }
    
}
