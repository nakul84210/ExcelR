package com.nakulxcode.Abstraction;

interface Fly1{
    void flyable();
    default void greet(){
        System.out.println("hello");
    }
}
abstract class Bird1 implements Fly{}
class Bird2 extends Bird1{
    @Override
    public void flyable(){
        System.out.println("flyable");
    }
}
public class inter_face1 {
    public static void main(String[] args) {
        Bird2 bird = new Bird2();
        bird.flyable();
    }
}
