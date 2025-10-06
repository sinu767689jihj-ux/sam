public class ThrowDemo {
    public static void main(String[] args){
        int a=10,b=5,c;
        try{
            c=a/b;
            throw new ArithmeticException("Srinu");
        }
        catch(ArithmeticException e)
        {
            System.out.println(e);
            System.out.println(e.getMessage());
        }
    }
}
