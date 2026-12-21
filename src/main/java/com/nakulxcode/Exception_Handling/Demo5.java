package com.nakulxcode.Exception_Handling;
// throw keyword
public class Demo5 {
    public static void main(String[] args) {
        System.out.println("Hello All");
        int age = 17;
        if (age >= 18) {
            System.out.println("You are eligible to vote");
        }else {
            try{
                throw new ArithmeticException("his/her age is less than 18");
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Rest of code");
    }
}
