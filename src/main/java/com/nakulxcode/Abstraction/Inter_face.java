package com.nakulxcode.Abstraction;

interface Fly{
    public void flyable();
}
class Bird implements Fly{
    public void flyable(){
        System.out.println("Bird is flying");
    }
}
class Aeroplane implements Fly{
    public void flyable(){
        System.out.println("Aeroplane is flying");
    }
}
public class Inter_face {
    public static void main(String[] args) {
        Aeroplane a = new Aeroplane();
        a.flyable();
        Bird b = new Bird();
        b.flyable();
    }
}
