package com.example;

public class StackAndHeapMemory {
    static void method1(){
        System.out.println("From method 1");
        method2();
    }
    static void method2(){
        System.out.println("From method 2");
    }

    public static void main(String[] args) {
        System.out.println("Main Method Start");
        method1();
        System.out.println("Main method ends");
    }
}
