//superclass
class Person{
    String name;
    int age;
    Person(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    void displayPesonDetails()
    {
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
}
//subclass
class Employee extends Person{
    int employeeId;
    Employee(String name,int age,int employeeId)
    {
        super(name, age);
        this.employeeId=employeeId;
    }
    void displayEmployeeDetails()
    {
        System.out.println("EmployeeId:"+employeeId);
    }
}
//sub sub class
class Manager extends Employee{
    String department;
    Manager(String name,int age,int employeeId,String department)
    {
        super(name, age, employeeId);
        this.department=department;
    }
    void displayManagerDetails()
    {
        System.out.println("Name:"+name+"\n"+"Age:"+age+"\n"+"EmployeeId:"+employeeId+"\n"+"Department:"+department);
    }
}
class MultilevelInheritnace{
    public static void main(String[] args)
    {
        Manager m=new Manager("srinu",25,56,"AI");
        m.displayManagerDetails();
    }
} 