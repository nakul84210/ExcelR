package com.nakulxcode.MultiThreading;

public class Demo6 {
    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello World");
            }
        };
        Thread thread1 = new Thread(runnable);
        thread1.start();
    }
}
