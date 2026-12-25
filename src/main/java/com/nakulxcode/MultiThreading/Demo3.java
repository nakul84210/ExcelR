package com.nakulxcode.MultiThreading;

class MyThread3 extends Thread{
    public MyThread3(String name){
        super(name);
    }
    @Override
    public void run() {
        for(int i=1; i<=10; i++){
            System.out.println(Thread.currentThread().getName()+":"+i);
            if(i == 5){
                try {
                    Thread.sleep(5000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
public class Demo3 {
    public static void main(String[] args){
        MyThread3 t1 = new MyThread3("MyThread 1");
        MyThread3 t2 = new MyThread3("MyThread 2");
        t1.start();
        t2.start();
    }
}
