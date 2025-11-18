package OOP.Inheritance;

class Country{
    public void countryMethod(){
        System.out.println("This is the method of the Country class");
    }
}

class State extends Country{
    public void stateMethod(){
        System.out.println("This is the method of the State class");
    }
}

class City extends State{
    public void cityMethod(){
        System.out.println("This is the method of the City class");
    }
}

class BigCity extends City{
    public void bigCityMethod(){
        System.out.println("This is the method of the BigCity class");
    }
}

class SmallCity extends City{
    public void smallCityMethod(){
        System.out.println("This is the method of the SmallCity class");
    }
}

//class Town extends BigCity, SmallCity{
//    public void townMethod(){
//        System.out.println("This is Multiple Inheritance not supported in Java directly");
//        System.out.println("the reason is that it leads to the diamond problem");
//        System.out.println("Diamond problem is a problem that arises when two Parent classes have a common child class");
//        System.out.println("In this case, the Town class is inheriting from two classes BigCity and SmallCity");
//        System.out.println("which can cause ambiguity in the Town class like which cityMethod should be called the one from BigCity or the one from SmallCity");
//        System.out.println("So, Java does not support Multiple Inheritance directly");
//        System.out.println("But it can be achieved using interfaces");
//        System.out.println("In the case of interfaces, the Town class can implement both the BigCity and SmallCity interfaces");
//        System.out.println("and then the Town class can have its own implementation of the cityMethod");
//    }
//}

public class HybridInheritance {
    public static void main(String[] args) {

        BigCity b = new BigCity();
        b.countryMethod();
        b.stateMethod();
        b.cityMethod();
        b.bigCityMethod();
        //b.smallCityMethod();    //smallCityMethod is not inherited in the BigCity class

        System.out.println("------------------------------------------------------");

        SmallCity s = new SmallCity();
        s.countryMethod();
        s.stateMethod();
        s.cityMethod();
        //s.bigCityMethod();      //bigCityMethod is not inherited in the SmallCity class
        s.smallCityMethod();

        System.out.println("------------------------------------------------------");

        City c = new City();
        c.countryMethod();
        c.stateMethod();
        c.cityMethod();
        //c.bigCityMethod();      //bigCityMethod is not inherited in the City class
        //c.smallCityMethod();    //smallCityMethod is not inherited in the City class

        System.out.println("------------------------------------------------------");

        State st = new State();
        st.countryMethod();
        st.stateMethod();
        //st.cityMethod();        //cityMethod is not inherited in the State class
        //st.bigCityMethod();     //bigCityMethod is not inherited in the State class
        //st.smallCityMethod();   //smallCityMethod is not inherited in the State class

        System.out.println("------------------------------------------------------");

        Country co = new Country();
        co.countryMethod();
        //co.stateMethod();        //stateMethod is not inherited in the Country class
        //co.cityMethod();         //cityMethod is not inherited in the Country class
        //co.bigCityMethod();      //bigCityMethod is not inherited in the Country class
        //co.smallCityMethod();    //smallCityMethod is not inherited in the Country class

        System.out.println("------------------------------------------------------");


    }


}
