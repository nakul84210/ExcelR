package com.nakulxcode.classess;
//interface inside interface
interface Example1{
    interface A{
        void show();
    }
}
class Test1 implements Example.A{
    @Override
    public void show() {
        System.out.println("Inside2 show");
    }
}
public class Demo6 {
    public static void main(String[] args) {
        Test1 test = new Test1();
        test.show();
    }
}
