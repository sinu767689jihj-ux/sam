import java.util.Scanner;
class Srinu
{
    void srinu(String name,String age)
    {
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
    void srinu(long aadhar,String dob)
    {
        System.out.println("Aadhar:"+aadhar);
        System.out.println("Date of Birth(DD/MM/YYYY):"+dob);
    }
    void srinu(char gender,String fatherName)
    {
        System.out.println("Gender:"+gender);
        System.out.println("Father Name:"+fatherName);
    }
    void srinu(String address,long phoneNo)
    {
        System.out.println("Address:"+address);
        System.out.println("Phone Number:"+phoneNo);
    }
}
public class OverLooading
 {
     public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the persons information:");
        int n=sc.nextInt();
        int i;
        Srinu s=new Srinu();
        for(i=1;i<=n;i++)
        {
            System.out.println("\nEnter Details for Member"+i+":");
            System.out.println("Enter Name :");
            String name=sc.next();
            System.out.println("Enter Age:");
            int age=sc.nextInt();
            System.out.println("Enter Aadhar Number:");
            long aadhar=sc.nextLong();
            System.out.println("Enter Date of Birth:");
            String dob=sc.next();
            System.out.println("Enter a Gender:");
            char gender=sc.next().charAt(0);
            System.out.println("Enter Father Name:");   
            String fatherName=sc.next();
            System.out.println("Enter Address:");
            String address=sc.next();
            System.out.println("Enter the phone Number:");
            long phoneNo=sc.nextLong();
            System.out.println("\n--Member"+i+"Details--");
            s.srinu(name,age);
            s.srinu(aadhar,dob);
            s.srinu(gender,fatherName);
            s.srinu(address,phoneNo);
        }
    } 
}