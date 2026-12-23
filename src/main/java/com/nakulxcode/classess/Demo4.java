package com.nakulxcode.classess;
// static inner class
public class Demo4 {
    static class Inside2{
        void show(){
            System.out.println("Hello All");
        }
    }
    public static void main(String[] args) {
        Inside2 i = new Inside2();
        i.show();
    }
}
