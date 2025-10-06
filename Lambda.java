interface Srinu{
    int add(int a,int b);
}
public class Lambda
{
    public static void main(String[] args)
    {
        Srinu s=(int a,int b)->{
            System.out.println("Addition:");
            return a+b;
        };
        Srinu S=(int m,int n)->{
            System.out.println("Substraction:");
            return m-n;
        };
        System.out.println(s.add(10,28));
        System.out.println(S.add(10,7));
    }
}