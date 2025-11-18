package OOP.Inheritance;

class Vehicle {
   public int noOfWheels(int wheels){
       return wheels;
   }
   public String color(String color){
       return color;
   }
   public String model(String model){
       return model;
   }
   public double price(double price) {
       return price;
   }

}
class Car extends Vehicle{

    public void carMethod(){
        System.out.println("This is the method of the Car class");
    }

}

class Audi extends Car{

    public void audiMethod(){
        System.out.println("This is the method of the Audi class");
    }

}





public class MultilevelInheritance {
    public static void main(String[] args) {

        Audi a = new Audi();
        System.out.println("The number of wheels in the Audi are: " + a.noOfWheels(4));       //noOfWheels method is inherited from the Vehicle class and overridden in the Car class and then inherited in the Audi class
        System.out.println("The color of the Audi is: " + a.color("Black"));
        System.out.println("The model of the Audi is: " + a.model("A6"));
        System.out.println("The price of the Audi is: " + a.price(100000000.00));

        System.out.println("------------------------------------------------------");

        a.carMethod();     //carMethod is inherited from the Car class and called using the object of the Audi class
        a.audiMethod();

        System.out.println("------------------------------------------------------");

        Car c = new Car();
        System.out.println("The number of wheels in the Car are: " + c.noOfWheels(4));
        System.out.println("The color of the Car is: " + c.color("Red"));
        System.out.println("The model of the Car is: " + c.model("A6"));
        System.out.println("The price of the Car is: " + c.price(5000000.00));

        System.out.println("------------------------------------------------------");

        c.carMethod();
        //c.audiMethod();

        System.out.println("------------------------------------------------------");

        Vehicle v = new Vehicle();
        System.out.println("The number of wheels in the Vehicle are: " + v.noOfWheels(4));
        System.out.println("The color of the Vehicle is: " + v.color("Blue"));
        System.out.println("The model of the Vehicle is: " + v.model("A6"));
        System.out.println("The price of the Vehicle is: " + v.price(1000000.00));

        System.out.println("------------------------------------------------------");

        //v.carMethod();
        //v.audiMethod();









    }
}
