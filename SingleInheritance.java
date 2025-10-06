//superclass
class Person
{
    String name;
    int age;
    Person(String name,int age)//constructor
    {
        this.name=name;
        this.age=age;
    }
    void displayPersonDetails()
    {
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
}
//subclass
class Student extends Person{
    int rollno;
    Student(String name,int age,int rollno)
    {
        super(name,age);
        this.rollno=rollno;
    }
    void displayStudentDetails()
    {
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("RollNo:"+rollno);
    }
}
class SingleInheritance
{
    public static void main(String[] args)
    {
        Student s=new Student("srinu",20,50);
        s.displayStudentDetails();
    }
}
