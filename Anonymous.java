import java.util.Scanner;
interface Department{
    void department(String name,int id,String hod);
}
interface Student{
    void student(int id,String name,int age);
}
public class Anonymous{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the department name:");
        String dname=sc.nextLine();
        System.out.println("Enter the department Id:");
        int did=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the HOD name:");
        String dhod=sc.nextLine();
        System.out.println("Enter the student id:");
        int sid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the student Name:");
        String sname=sc.nextLine();
        System.out.println("Enter the student Age:");
        int sage=sc.nextInt();
        Department d=new Department(){
            public void department(String n,int id,String hod)
            {
                System.out.println("Department name:"+n);
                System.out.println("Department Id:"+id);
                System.out.println("HOD name:"+hod);
            }
        };
        Student s=new Student() {
            public void student(int id,String name,int age)
            {
                System.out.println("Student Id:"+id);
                System.out.println("Student Name:"+name);
                System.out.println("Student Age:"+age);
            }
        };
        s.student(sid,sname,sage);
        d.department(dname,did,dhod);
    }
}



