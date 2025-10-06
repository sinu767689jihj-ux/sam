import java.util.Scanner;
class Student{
    int rollno;
    String name;
    int marks;
    Student()
    {
        rollno=25;
        name="srinu";
        marks=675;
    }
    Student(int r,String s,int m)
    {
        rollno=r;
        name=s;
        marks=m;
    }
    void display()
    {
        System.out.println("rollno"+rollno);
        System.out.println("name:"+name);
        System.out.println("marks"+marks);
    }
}
class ConstructorOverLoading{
       public static void main(String[] args)
       {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rollno:");
        int r=sc.nextInt();
        System.out.println("Enter name:");
        String n=sc.next();
        System.out.println("Enter marks:");
        int m=sc.nextInt();
        Student s=new Student();
        s.display();
        Student s1=new Student(r,n,m);
        s1.display();
       }
}