class AgeException extends Exception{
    public AgeException(String message)
    {
        super(message);
    }
}
//main class
class ExceptionDemo
{
    public static void checkAge(int Age)throws AgeException{
        if(Age<0||Age>150){
            throw new AgeException("Invalid age:"+Age);
    }
    else{
        System.out.println("Age is valid:"+Age);
    }
}
public static void main(String args[])
{
    try{
        checkAge(25);
        checkAge(-5);
    }
    catch(AgeException e)
    {
        System.out.println("caught exception:"+e.getMessage());
    }
}
}