package OOP.AllAboutThisAndSuper;

public class AllAboutThis {
    int a;
    int b;

    public AllAboutThis() {
        this(5, 10);              //this keyword is used to calling another constructor of the same class
    }

    public AllAboutThis(int a, int b) {
        this.a = a;
        this.b = b;              //this keyword is used to refer to the current object of the class
    }

    public void display() {
        System.out.println("The value of a is: " + a);
        System.out.println("The value of b is: " + b);

        this.newMethod();          //this keyword is used to call the method of the current class
        this.staticMethod();       //this keyword is used to call the static method of the current class
    }

    public void  newMethod(){
        System.out.println("This is the new method");
    }

    public static void staticMethod(){
        System.out.println("This is the static method");

       // this.newMethod();          //this keyword is not allowed to use in static method
    }

    AllAboutThis setValues(int a, int b){
        this.a = a;
        this.b = b;
        return this;               //this keyword is used to return the current object of the class
    }


    public static void main(String[] args) {
        AllAboutThis obj = new AllAboutThis(10, 20);
        obj.display();

        System.out.println("------------------------------------------------------");

        AllAboutThis obj1 = new AllAboutThis();
        obj1.display();
       // obj1.setValues(50, 100).display();           //it is also possible

        System.out.println("------------------------------------------------------");

        AllAboutThis obj2 = new AllAboutThis();
        obj2.setValues(100, 200).display();       //


    }
}
