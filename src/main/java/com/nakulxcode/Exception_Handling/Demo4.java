package com.nakulxcode.Exception_Handling;
// Nested try-catch
public class Demo4 {
    public static void main(String[] args) {
        System.out.println("Hello All");
        int arr[] = {1,2};
        try {
            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e) {
                System.out.println("first inner try catch was handled");
            }
            try {
                System.out.println(arr[10]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("second inner try catch was handled");
            }
        }
        catch(Exception e){
            System.out.println("Parent handled the exception");
        }
        System.out.println("Hello All");
    }
}
