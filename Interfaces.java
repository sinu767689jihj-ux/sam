interface HODs
{
     void AIDS(String name,String qualification,int years);
     void AIML(String name,String qualification,int years);
     void CSE(String name,String qualification,int years);
     void ECE(String name,String qualification,int years);
     void CIVIL(String name,String qualification,int years);
     void MECH(String name,String qualification,int years);
     void EEE(String name,String qualification,int years);
}
class Principal implements HODs{
    //@overide
    public void AIDS(String name,String qualification,int years)
    {
        System.out.println("AIDS HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience:"+years);
    }
    //@Override
    public void AIML(String name,String qualification,int years)
    {
        System.out.println("AIML HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience"+years);   
    }
    //Override
    public void CSE(String name,String qualification,int years)
    {
        System.out.println("CSE HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience:"+years);
    }
    //@Override
    public void ECE(String name,String qualification,int years)
    {
        System.out.println("ECE HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience"+years);
    }
    //@Override
    public void CIVIL(String name,String qualification,int years)
    {
        System.out.println("CIVIL HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience:"+years);
    }
    //@Override
    public void MECH(String name,String qualification,int years)
    {
        System.out.println("MECH HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience:"+years);
    }
    @Override
    public void EEE(String name,String qualification,int years){
    System.out.println("EEE HOD NAME:"+name);
        System.out.println("QUALIFICATION:"+qualification);
        System.out.println("How Many Years Experience:"+years);
    }
}
class Interfaces{
    public static void main(String[] args)
    {
        HODs hod=new Principal();//Upacasting
        hod.CSE("Mr.RamanaReddy","MTECH&BTech",13);
        hod.EEE("Dr.R.Murugesan","MTech",10);
        hod.AIDS("Dr.K.Navaz","MTech(CSE)",13);
        hod.AIML("Dr.K.Navaz","MTech(CSE)",13);
        hod.CIVIL("Dr.J.GuruJawahar","MTech&Ph.D",12);
        hod.MECH("Dr.B.SudheerReddy","MTech",7);
     }
}