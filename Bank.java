public class Bank{
    static  int currentBalence=1000;
    public static void greetCustomer(){
    System.out.println("Dear customer'RAKESH REDDY' welcome to our bank");
}
public void deposit(int amount){
    currentBalence=currentBalence+amount;
    System.out.println("your amount is succesfully deposited");
}
public static void withdrawl(int amount){
    currentBalence=currentBalence-amount;
    System.out.println("your amount is withdrawn sucessfully");
}
public int getcurrentBalance(){
    return currentBalence;
}
public static void main (String[] args){
    Bank bank=new Bank();
    greetCustomer();
      System.out.println("Dear 'RAKESH REDDY' your current balance is:"+bank.getcurrentBalance());
    bank.deposit(10000);
      System.out.println("Dear 'RAKESH REDDY' your current balance is:"+bank.getcurrentBalance());
    Bank.withdrawl(1);
  System.out.println("Dear 'RAKESH REDDY' your current balance is:"+bank.getcurrentBalance());
}

}
