package com.nakulxcode.MultiThreading;

class MyThread5 implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello All");
    }
}
public class Demo5 {
    public static void main(String[] args) {
        MyThread5 myThread5 = new MyThread5();
        Thread thread1 = new Thread(myThread5);
        thread1.start();
    }
}
