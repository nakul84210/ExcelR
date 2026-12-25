package com.nakulxcode.MultiThreading;

interface A{
    void show();
}
public class Demo7 {
    public static void main(String[] args) {
        A obj = () -> {
            System.out.println("Hello World");
        };
        obj.show();
    }
}
