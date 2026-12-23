package com.nakulxcode.Exception_Handling;
// Exception Chaining
public class Demo8 {
    public static void main(String[] args) {
        System.out.println("Hello World");
        try {
            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("here we got mathematical exception", e);
            }
        } catch (Exception e) {
            System.out.println("new exception " + e.getMessage());
            System.out.println("original exception " + e.getCause());
        }
        System.out.println("Rest of code");
    }
}
