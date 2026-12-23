package com.nakulxcode.classess;
// Member inner class
public class Demo {
    class Inside{
        void show(){
            System.out.println("Inside Inside");
        }
    }

    public static void main(String[] args) {
        Demo demo = new Demo();
        Inside i = demo.new Inside();
        i.show();
    }
}
