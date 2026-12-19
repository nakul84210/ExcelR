package com.nakulxcode.constructor;

public class copy_cons {
    int id;
    String name;
    copy_cons(int x, String y) {
        id=x;
        name=y;
        System.out.println("Employee id "+id);
        System.out.println("Employee name "+name);
    }
    copy_cons(copy_cons obj) {
        System.out.println("Employee id "+obj.id);
        System.out.println("Employee name "+obj.name);
    }
    public static void main(String[] args) {
        copy_cons obj = new copy_cons(100, "Nakul");
        copy_cons obj2 = new copy_cons(obj);
    }
}
