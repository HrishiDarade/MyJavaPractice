package OOP.Polymorphism;

class Student{
    public void name(){
        System.out.println("Student name is: HD ");
    }
    public void age(){
        System.out.println("Student age is: 16 ");
    }
    public void marks(){
        System.out.println("Student marks are: 100 ");
    }
}

class CollegeStudent extends Student{
    public void name(){
        System.out.println("College student name is: Hrishi ");
    }
    public void age(){
        System.out.println("College student age is: 22 ");
    }

}


public class MethodOverriding {
    public static void main(String[] args) {
        Student s = new Student();
        s.name();
        s.age();
        s.marks();

        System.out.println("------------------------------------------------------");

        CollegeStudent cs = new CollegeStudent();
        cs.name();
        cs.age();
        cs.marks();

        System.out.println("------------------------------------------------------");

        Student s1 = new CollegeStudent();         //this will call the methods in child class because the first compiler will check the methods in the Parent class
        s1.name();                                 // then the jvm at the run time will check the methods in the child class
        s1.age();                                  // and then the methods in the child class will be called
                                                  // this is known as runtime polymorphism or dynamic polymorphism or method overriding or late binding

        s1.marks();                             // marks() method is not present in the child class so it will call the method from the parent class


    }
}
