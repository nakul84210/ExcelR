package com.nakulxcode.constructor;
//To refer instance variables of the current object
public class cons2 {
    int id;
    String name;
    cons2(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public static void main(String[] args) {
        cons2 obj = new cons2(101, "Nakul");
        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}
