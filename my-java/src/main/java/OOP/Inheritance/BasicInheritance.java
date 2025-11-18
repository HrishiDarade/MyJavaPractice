package OOP.Inheritance;

class Parent{
    public void parentMethod(){
        System.out.println("Parent");
    }
}
class Child extends Parent{
    public void childMethod(){
        System.out.println("Child");
    }
}

public class BasicInheritance {
    public static void main(String[] args) {
        Parent p = new Parent();
        p.parentMethod();
        //p.childMethod();

        Child c = new Child();
        c.childMethod();
        c.parentMethod();

        Parent p1 = new Child();
        p1.parentMethod();
        //p1.childMethod();

        //Child c1 = new Parent();
    }
}
