package com.nakulxcode.constructor;

public class cons_overloading {
    cons_overloading(){
        System.out.println("Hello All");
    }
    cons_overloading(int x){
        System.out.println(x+100);
    }
    cons_overloading(int x,int y){
        System.out.println(x+y);
    }
    cons_overloading(String x){
        System.out.println("Hello "+x);
    }
    cons_overloading(String x,int y){
        System.out.println("employee id "+y);
        System.out.println("employee name "+x);
    }

    public static void main(String[] args) {
        cons_overloading obj = new cons_overloading();
        cons_overloading obj1 = new cons_overloading(10);
        cons_overloading obj2 = new cons_overloading(10,20);
        cons_overloading obj3 = new cons_overloading("Nakul");
        cons_overloading obj4 = new cons_overloading("Nakul",20);
    }
}
