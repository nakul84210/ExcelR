package com.nakulxcode.Exception_Handling;
// Unchecked (Arithmatic Exception)
public class Demo1 {
    public static void main(String[] args) {
        System.out.println("Hello All");
        int a = 10, b = 0;
        try{
            System.out.println(a/b);
        }catch(ArithmeticException e){
            System.out.println(e);
        }
        System.out.println("Rest of code");
    }
}
