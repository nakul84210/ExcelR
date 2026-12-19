package com.nakulxcode.Abstraction;
// PUBLIC > PROTECTED > DEFAULT > PRIVATE
abstract class abstractA{
    abstract void show1();
    abstract void show2();
    void abs_display(){
        System.out.println("abs display");
    }
}
class abstractB extends abstractA{
    void show1(){
        System.out.println("Hello From show1");
    }
    void show2(){
        System.out.println("Hello From show2");
    }
}
public class Abst {
    public static void main(String[] args) {
        abstractB abs = new abstractB();
        abs.show1();
        abs.show2();
    }
}
