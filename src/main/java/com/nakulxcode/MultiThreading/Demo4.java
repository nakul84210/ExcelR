package com.nakulxcode.MultiThreading;

// Handling The Interrupted Exception
class  MyThread4 extends Thread{
    public MyThread4(String name){
        super(name);
    }
    public void run(){
        System.out.println(Thread.currentThread().getName()+" "+"execution started");
        try {
            Thread.sleep(5000);
        }catch (InterruptedException e){
            System.out.println("Exception Handled");
        }
        System.out.println(Thread.currentThread().getName()+" "+"execution finished");
    }
}
public class Demo4 {
    public static void main(String[] args) {
        MyThread4 t1 = new MyThread4("t1");
        t1.start();
        t1.interrupt();
    }
}
