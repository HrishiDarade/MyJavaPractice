package com.example;

public class StackHeapMemory {
    int num;                    //this is instance variable //variable num is created on the heap memory

    StackHeapMemory(int num){                //constructor is created on the heap memory
        this.num = num;                      //this.num is created on the stack memory
    }

    public void add(){                      //method add is created on the heap memory
        int a = 1;                         //variable a is created on the stack memory
        int b = 3;                        //variable b is created on the stack memory
        int c = a+b;                     //variable c is created on the stack memory
        System.out.println(c);
    }

    public static void main(String[] args) {
        StackHeapMemory obj = new StackHeapMemory(10);          //object obj is created on the heap memory
        obj.add();                                               //method add is called
        System.out.println(obj.num);                                    //variable num is printed
    }
}


//this is a simple example of stack and heap memory
//in this example, we have a class StackHeapMemory with a variable num and a method add
//in the main method, we create an object of StackHeapMemory class and call the add method
//when the add method is called, it creates three local variables a, b, and c on the stack memory
//the values of a and b are assigned and then added to get the value of c
//the value of c is printed to the console
//once the add method is executed, the local variables a, b, and c are removed from the stack memory
//the object obj is created on the heap memory and the add method is called
//the object obj is removed from the heap memory once the main method is executed
