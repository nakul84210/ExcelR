package com.nakulxcode.Exception_Handling;
//NULLPOINTEXCEPTION
public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello All ----1000 lines");
        String s = null;
        try{
            System.out.println(s.length());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("rest of code");
    }
}
