package com.nakulxcode.Exception_Handling;

import java.io.FileNotFoundException;

// throw checked exception
public class Demo6 {
    public static void main(String[] args) {
        int age = 17;
        if (age >= 18) {
            System.out.println("You are eligible to vote");
        }else{
            try{
                throw new FileNotFoundException("his/her age is less than 18");
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Rest of code");
    }
}
