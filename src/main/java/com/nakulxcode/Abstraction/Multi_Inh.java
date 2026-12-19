package com.nakulxcode.Abstraction;
//MULTIPLE INHERITANCE BY INTERFACES
interface A{
    void show();
}
interface B{
    void display();
}
class C implements A,B{
    @Override
    public void show() {
        System.out.println("show");
    }
    @Override
    public void display() {
        System.out.println("display");
    }
}
public class Multi_Inh {
    public static void main(String[] args) {
        C c = new C();
        c.show();
        c.display();
    }
}
