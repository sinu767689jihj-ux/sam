public class MultiCatch {
    public static void main(String[] args)
    {
        try{
            String str=null;
            int[] numbers=new int[5];
            System.out.println(str.length());
            numbers[10]=100;
        }
        catch(NullPointerException e)
        {
            System.out.println("Error:Nullreference accessed:");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Error:Array index is out of bounds");
        }
        catch(Exception e)
        {
            System.out.println("Error:An unexceted exception occurred:");
        }
        finally{
            System.out.println("Error:This block executes regardless of an exception:");
        }
        System.out.println("Program continues after handling exceptios");
    }
    
}
