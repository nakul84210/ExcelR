package com.nakulxcode.MultiThreading;
// By Implementing The Runnable Interface
class MyThread1 implements Runnable{

    @Override
    public void run() {
        for(int i=0;i<10;i++){
            System.out.println("This is "+Thread.currentThread().getName()+" i value "+i);
        }
    }
}
public class Demo1 {
    public static void main(String[] args) {
        MyThread1 m1 = new MyThread1();
        MyThread1 m2 = new MyThread1();
        Thread t1 = new Thread(m1);
        Thread t2 = new Thread(m2);
        t1.start();
        t2.start();
    }
}
