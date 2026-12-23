package com.nakulxcode.classess;
// Local inner class
public class Demo3 {
    void greet(){
        class Inside{
            void show(){
                System.out.println("Hello All");
            }
        }
        Inside i = new Inside();
        i.show();
    }
    public static void main(String[] args) {
        Demo3 demo = new Demo3();
        demo.greet();
    }
}
