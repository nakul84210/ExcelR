package com.nakulxcode.constructor;
//5. To return current object
public class cons {

    void show(){
        System.out.println("Good Afternoon All");
    }

    cons display(){
        System.out.println("Hello All");
        return this;
    }
    public static void main(String[] args) {
        cons cons = new cons();
        cons.display();
        cons.display().show();
    }
}
