package com.nakulxcode.inheritance;

class inhA{
    int x = 100;
    void greet(){
        System.out.println("hello");
    }
}
class inhB extends inhA{
    int x = 200;
    void greet(){
        System.out.println("hello Everyone");
    }
}
public class inh {
    public static void main(String[] args) {
    inhB b = new inhB();
    b.greet();
    System.out.println(b.x);
    inhA b1 = new inhB();
    b1.greet();
        System.out.println(b1.x);
    }
}
