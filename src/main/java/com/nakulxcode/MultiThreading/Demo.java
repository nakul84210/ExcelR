package com.nakulxcode.MultiThreading;
// MultiThreading By Extending Thread Class
class MyThread extends Thread{
    public MyThread(String name){
        super(name);
    }
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("This is "+Thread.currentThread().getName()+" i value "+i);
        }
    }
}
public class Demo {
    public static void main(String[] args) {
        MyThread m1 = new MyThread("M1");
        MyThread m2 = new MyThread("M2");
        m1.start();
        m2.start();
    }
}
