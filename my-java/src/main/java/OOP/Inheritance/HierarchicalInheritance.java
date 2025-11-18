package OOP.Inheritance;

class Fruit{
    public String color(String color){
        return color;
    }
    public String taste(String taste){
        return taste;
    }
}

class Apple extends Fruit{
    public void appleMethod(){
        System.out.println("This is the method of the Apple class");
    }
}

class Mango extends Fruit{
    public void mangoMethod(){
        System.out.println("This is the method of the Mango class");
    }
}

class Banana extends Fruit{
    public void bananaMethod(){
        System.out.println("This is the method of the Banana class");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {

        Apple a = new Apple();
        System.out.println("The color of the Apple is: " + a.color("Red"));
        System.out.println("The taste of the Apple is: " + a.taste("Sweet"));
        a.appleMethod();
        //a.mangoMethod();    //mangoMethod is not inherited in the Apple class
        //a.bananaMethod();   //bananaMethod is not inherited in the Apple class

        System.out.println("------------------------------------------------------");

        Mango m = new Mango();
        System.out.println("The color of the Mango is: " + m.color("Yellow"));
        System.out.println("The taste of the Mango is: " + m.taste("Sweet"));
        m.mangoMethod();

        System.out.println("------------------------------------------------------");

        Banana b = new Banana();
        System.out.println("The color of the Banana is: " + b.color("Yellow"));
        System.out.println("The taste of the Banana is: " + b.taste("Sweet"));
        b.bananaMethod();

        System.out.println("------------------------------------------------------");

    }
}
