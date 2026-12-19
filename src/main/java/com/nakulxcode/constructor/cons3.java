package com.nakulxcode.constructor;
//To call current class method
public class cons3 {
    void greet(){
        System.out.println("Hello World");
        this.sayMorning();
    }
    void sayMorning(){
        System.out.println("Hello Morning");
    }
    public static void main(String[] args) {
        cons3 obj = new cons3();
        obj.greet();
    }
}
