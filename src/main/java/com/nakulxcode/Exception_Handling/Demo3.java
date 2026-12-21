package com.nakulxcode.Exception_Handling;
// Handling Multiple Exceptions
public class Demo3 {
    public static void main(String[] args) {
        System.out.println("Hello All");
        int arr[] = {1,2};
        try{
            System.out.println(arr[10]);
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage()+" Arithmatic catch was handled");
        }
        catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage()+" StringIndexOutOfBounds catch was handled");
        }
        catch(Exception e){
            System.out.println("Parent handled the exception");
        }
    }
}
