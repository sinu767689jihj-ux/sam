import java.util.Scanner;
class Student{
    int RollNo;
    String name;
    int marks;
    Student(int r,String s,int m)
    {
        RollNo=r;
        name=s;
        marks=m;
    }
    void display()
    {
        System.out.println("RollNo"+RollNo);
        System.out.println("Name:"+name);
        System.out.println("Marks"+marks);
    }
}
class ConstructorStudent
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr ROLLNO");
        int rollno=sc.nextInt();
        System.out.println("Enter name");
        String name=sc.next();
        System.out.println("Enter Marks");
        int marks=sc.nextInt();
        Student s=new Student(rollno,name,marks);
        s.display();
    }
}