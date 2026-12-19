package com.nakulxcode.polymorphism;

class A{
    void show1(){
        System.out.println("Hello A");
    }
    void display1(){
        System.out.println("good afternoon");
    }
}

class B extends A{
    void show1(){
        System.out.println("Hello Everyone");
    }
    void greet(){
        System.out.println("good morning");
    }
}

public class upcasting {
    public static void main(String[] args) {
        A b = new B(); //Upcasting
        b.show1();
        b.display1();
        B b2 = (B)b; //Downcasting
        b2.show1();
        b2.greet();
        b2.display1();
    }
}
