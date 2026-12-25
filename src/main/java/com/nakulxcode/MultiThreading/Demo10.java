package com.nakulxcode.MultiThreading;

public class Demo10 {
    static Object lock1 = new Object();
    static Object lock2 = new Object();
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 is holding lock1");
                synchronized (lock2) {
                    System.out.println("Thread1 is holding lock2");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread2 is holding lock2");
                synchronized (lock1) {
                    System.out.println("Thread2 is holding lock1");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
