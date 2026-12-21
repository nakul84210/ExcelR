package com.nakulxcode.Exception_Handling;
// exception propagation checked exception

import java.io.IOException;

public class Demo7 {
    void m() throws IOException{
        throw new IOException("IOException occured");
    }
    void n() throws IOException{
        m();
    }
    public static void main(String[] args) {
        System.out.println("Hello World");
        Demo7 demo = new Demo7();
        try{
            demo.n();
        }catch (IOException e){
            System.out.println("exception handled in main");
        }
        System.out.println("Rest of code");
    }
}
