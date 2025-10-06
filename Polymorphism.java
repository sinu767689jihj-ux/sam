//superclass
class Animal{
    void makesound()
    {
        System.out.println("Animal makes a sound:");
    }
}
class Dog extends Animal{
    void makesound()
    {
        System.out.println("Dog barks:");
    }
}
class Lion extends Animal{
    void makesound()
    {
        System.out.println("LION ROARS");
    }
}
//main class
class Polymorphism{
    public static void main(String[] args)
    {
        Animal d=new Dog();//upcastig
        Animal l=new Lion();//upcasting
        d.makesound();
        l.makesound();
    }
}