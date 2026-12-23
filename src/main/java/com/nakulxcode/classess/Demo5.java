package com.nakulxcode.classess;
//nested interface class inside interface
class Example{
    interface A{
        void show();
    }
}
class Test implements Example.A {
    @Override
    public void show() {
        System.out.println("Inside2 show");
    }
}
public class Demo5 {
    public static void main(String[] args) {
        Test test = new Test();
        test.show();
    }
}
