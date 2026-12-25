package com.nakulxcode.MultiThreading;

// Thread.sleep()
class MyThread2 extends Thread{
    @Override
    public void run() {
        System.out.println("MyThread2 is running");
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            System.out.println("MyThread2 is interrupted");
        }
        System.out.println("MyThread2 is finished");
    }
}
public class Demo2 {
    public static void main(String[] args) {
        MyThread2 myThread2 = new MyThread2();
        myThread2.start();
    }
}
