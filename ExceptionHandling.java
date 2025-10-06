public class ExceptionHandling {
    public static void main(String[] args)
    {
        try{
            int result=10/0;
        }
        catch(ArithmeticException e)
        {
            System.out.println("Error:Division by Zero is not allowed:");
        }
        try{
            int number[]=new int[5];
            number[10]=100;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Error:Array index is out of bounds:");
        }
        finally{
            System.out.println("This block exxcutes regardless of an exception:");
        }
        System.out.println("Program continue after exception handling:");
    }
}
