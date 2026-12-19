class Employee
{
    int id;
    String name;
    double salary;
    int age;
    
    void display()
    {
        System.out.println("Id:"+id);
        System.out.println("Nmae:"+name);
        System.out.println("salary:"+salary);
        System.out.println("Age:"+age);
    }
}

//types of inheritance
//single-one parent-one child
//multilevel-grandparent-parent-child
//mulitple inheritance-two parent having same child
//hierachial inheritance-one parent with multiple child
//hybrid inheritance

// extends:to inherit parent class to child class
class SDE extends Employee
{

}
class Sales extends Employee
{

}
class Marketing extends Employee
{

}





class Inheritance
{
    public static void main(String[] args) 
    {
        SDE s1=new SDE();
        s1.id=1;
        s1.name="MK";
        s1.salary=500000;
        s1.age=18;
        s1.display();

        Sales sl1=new Sales();
        sl1.id=2;
        sl1.name="kishore";
        sl1.salary=100000;
        sl1.age=19;
        sl1.display();

        
    }
}