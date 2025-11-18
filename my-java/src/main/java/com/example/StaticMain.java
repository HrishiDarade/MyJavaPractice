package com.example;

class StaticComponent{
    static int staticVariable;

    static {
        System.out.println("Static block of StaticComponent");
        staticVariable = 10;
    }

    static void staticMethod(){
        System.out.println("Static method of StaticComponent");
    }
}


public class StaticMain {
    static{
        System.out.println("Static block of StaticMain");
    }
    public static void main(String[] args) {
      StaticComponent.staticVariable = 20;
        StaticComponent.staticMethod();
    }
}
