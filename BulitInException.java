public class BulitInException {
    public static void main(String[] args)
    {
        try
        {
            int result=10/0;
        }
        catch(ArithmeticException e)
        {
            System.out.println("Error:Division by zero is not allowed:");
        }
        try{
            int[] numbers=new int[5];
            numbers[10]=100;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Error:Array index is out of bounds:");
        }
        try{
            String str="abc";
            int number=Integer.parseInt(str);
        }
        catch(NumberFormatException e)
        {
            System.out.println("Error:Invalid number format:");
        }
        try{
            String str=null;
            System.out.println(str.length());
        }
        catch(NullPointerException e)
        {
            System.out.println("Error:Nill refernce accessed:");
        }
        try{
            String[] data={"10","20","30"};
            for(int i=0;i<-data.length;i++)
            {
                System.out.println(Integer.parseInt(data[i]));
            }
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("ErroR.array index is out of bounds");
        }
        catch(NumberFormatException e)
        {
            System.out.println("Error.Invalid number format");
        }
        catch(NullPointerException e)
        {
            System.out.println("Error.Null refrence accessed");
        }
        System.out.println("Program continues after handling exceptions");
    }
}
