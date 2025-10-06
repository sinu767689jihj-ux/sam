public class StringPool
{
    public static void main(String[] args)
    {
        String a="raja";
        String b=new String("raja");
        String c="Raja";
        if(a==b)
        {
            System.out.println("same address:");
        }
        if(a.equalsIgnoreCase(c))
        {
            System.out.println("Same content:");
        }
    }
}