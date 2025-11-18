package OOP.Inheritance;

class A {
     public void display(){
         System.out.println("Message from Parent class");
     }
     static void staticParent(){
         System.out.println("Static method of the Parent class");
     }
     protected void protectedMethod(){
         System.out.println("Protected method of the Parent class");
     }
     private void privateMethod(){
         System.out.println("Private method of the Parent class");  // private method is not accessible in the child class
     }

//     default void defaultMethod(){
//         System.out.println("Default method of the Parent class");
//     }

}

class B extends A {
    public void display(){
        System.out.println("Message from Child class");
    }
    static void staticChild(){
        System.out.println("Static method of the Child class");
    }


}














public class SingleInheritance {
    public static void main(String[] args) {
        A obj = new B();
        obj.display();

        B b = new B();
        b.display();
        b.protectedMethod();
        //b.privateMethod();         //private method is not accessible in the child class

        A a = new A();
        a.display();
        a.protectedMethod();
        //a.privateMethod();         //private method is not accessible in other class except the class in which it is declared i am trying to access it in the SingleInheritance class

        B.staticParent();
        B.staticChild();
        A.staticParent();

        //A.staticChild();



    }
}
