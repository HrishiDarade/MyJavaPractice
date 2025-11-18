package OOP.Inheritance;

public interface DummyInterface {
    String toString();   //this is the abstract method of the interface


    default void defaultMethod(){                                   //this is the default method of the interface
        System.out.println("Default method of the interface");
    }

    static void staticMethod(){                                     //this is the static method of the interface
        System.out.println("Static method of the interface");
    }
}

class New implements DummyInterface{
    @Override
    public String toString() {
        return "Hello this is the overridden abstract method";                     //overriding the abstract method of the interface
    }
    public void defaultMethod(){
        System.out.println("Overridden default method");                 //overriding the default method of the interface
    }

    public static void main(String[] args) {
        New n = new New();
        System.out.println(n.toString());
        n.defaultMethod();                              //default method is not overridden in the New class still it can be accessed
        DummyInterface.staticMethod();                 //static method is accessed using the interface name
       // n.staticMethod();                              //static method is not accessed using the object of the class
    }
}
