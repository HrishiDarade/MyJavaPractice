package OOP.Polymorphism;

import java.util.Arrays;

class Animal{

}
class Monkey extends Animal{

}


public class MethodOverloading {

    public void display(){
        System.out.println("No arguments ");
    }

    public void display(String s){
        System.out.println("String argument: " +s);
    }

    public void display(int i){
        System.out.println("Int argument: " +i);
    }

    public void display(String s, int i){
        System.out.println("String and int argument: " +s + " " + i);
    }

    public String display(String s, int i, String s1){
        System.out.println("String and int argument: " +s+ " " +i);
        return s1;
    }

    public void display(Object o){
        System.out.println("Object argument ");
    }

//    public void display(StringBuffer sb){
//        System.out.println("StringBuffer argument ");
//    }

    public void display(int... i){                      //if we are not passing any value still this method will be called
        System.out.println("Var-args method "+ Arrays.toString(i));
    }

    public void display(Animal a){
        System.out.println("Animal class argument ");
    }
    public void display(Monkey m){
        System.out.println("Monkey class argument ");
    }


    public static void main(String[] args) {

        MethodOverloading m = new MethodOverloading();

        m.display();                                                     //method with no arguments will be called
        m.display("Hrishi");                                         //method with string argument will be called
        m.display(10);                                              //method with int argument will be called
        m.display("Hrishi", 10);                                  //method with string and int argument will be called
        m.display("Hrishi", 10, "Hello");                        //method with string and int argument will be called

        m.display('a');            //in overloading if the current method signature is not present then the compiler will automatically promote the argument to the next level
                                    // like byte -> short -> int -> long -> float -> double
                                    // char -> int -> long -> float -> double
                                    //  this is known as the automatic type promotion in overloading

        m.display(new Object());
       // m.display(null);
        m.display(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);       //var-args method will be called


        Animal a = new Animal();
        m.display(a);           //Animal class argument will be called

        Monkey monkey = new Monkey();
        m.display(monkey);       //Monkey class argument will be called

        Animal animal = new Monkey();
        m.display(animal);      //Animal class argument will be called

















        /*
        for calling the particular methods the compiler checks the method signature and then it calls the method
        according to the arguments passed in the method.

        the method signature is the method name and the arguments passed in the method.
        like method(int i) is different from method(String s) and method(String s, int i) is different from both of them.

        the method overloading is also known as compile-time polymorphism or static polymorphism or Early binding.

         */

    }
}
