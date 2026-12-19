package com.nakulxcode.polymorphism;

//METHOD OVERRIDING

class Aon{
    void show(){
        System.out.println("Hello from A");
    }
}

class Bon extends A{
    void show(){
        System.out.println("Hello from B");
    }
}

public class Demo {
    public static void main(String[] args) {
        Bon b = new Bon();
        b.show();
    }
}
