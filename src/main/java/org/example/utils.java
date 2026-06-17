package org.example;

public class utils {

    public static void main(String[] args) {
        System.out.println("Hello this is utils 1");

        printMyName();
        printIntro();

        int result = addNumbers(5, 10);

        checkEvenOdd(result);

        printLoop();

        String message = getMessage();
        System.out.println("Message: " + message);

        // array example
        int[] arr = {1, 2, 3};
        System.out.println("Array elements:");
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }

        // simple condition
        if(result > 10){
            System.out.println("Result is greater than 10");
        } else {
            System.out.println("Result is small or equal to 10");
        }
    }

    static void printMyName(){
        System.out.println("Hello this is my name - Apurva Gaurav");
    }

    static void printIntro(){
        System.out.println("Starting the program...");
        System.out.println("Initializing values");
        System.out.println("Ready to execute");
    }

    static int addNumbers(int a, int b){
        int sum = a + b;
        System.out.println("Adding numbers: " + a + " + " + b);
        System.out.println("Result is: " + sum);
        return sum;
    }

    static void checkEvenOdd(int num){
        if(num % 2 == 0){
            System.out.println(num + " is even");
        } else {
            System.out.println(num + " is odd");
        }
        System.out.println("Check complete");
    }

    static void printLoop(){
        System.out.println("Printing numbers from 1 to 5");
        for(int i = 1; i <= 5; i++){
            System.out.println("Number: " + i);
        }
        System.out.println("Loop finished");
    }

    static String getMessage(){
        String msg = "Learning Java is fun";
        System.out.println("Returning a message");
        return msg;
    }
}