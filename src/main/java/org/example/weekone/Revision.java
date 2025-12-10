package org.example.weekone;

public class Revision {

    static void doWhileLoopExercise(){

        // sum numbers from 10 to 1
        int i = 1;
        int sum = 0;

        do{
            sum += i;
            i++;
        }

        while (i <= 10);
        System.out.println("Sum is:" + sum);
    }

    // write a method that checks if a number is even
    public static void isNumberEven(int number){
        if (number % 2 == 0) System.out.printf("The number: %d is even\n", number);
        else System.out.printf("The number %d is odd\n", number);
    }
    public static boolean isEven(int number){
       return number % 2 ==0;
    }

    // write a method that print multiplication table up to 12 for a specific number

    public static void printMultiplicationTable(int number) {
        for (int i = 1; i <= 12; i++) {
            int result = number * i;
            System.out.println(number + " x " + i + " = " + result);
        }
    }

    // create a method that returns the sum of any two numbers

    public static void sumOfTwoNumbers(int firstNumber, int secondNumber){
        int sum = firstNumber + secondNumber;
        System.out.printf("The sum of %d and %d is %d", firstNumber, secondNumber, sum);
    }

    //String Manipulation
    public static void stringManipulation(){
        String firstName = "Mercy";
        String firstNameLower = "mercy";
        String firstNameWithSpace = "   Mercy";
        String otherName = "Onyekachukwu";
        String lastName = "Nwamannah";
        String phoneNumber = "08161108707";

        System.out.println(firstName.length());
        System.out.println(firstName.toLowerCase());
        System.out.println(firstName.toUpperCase());

        System.out.println(firstName.concat(" " + lastName));
        System.out.println(firstName.concat(" ").concat(lastName));

        System.out.println(phoneNumber.indexOf('6'));
        System.out.println(firstName.lastIndexOf('n')); // no n in Mercy
        System.out.println(firstName.charAt(4));

        System.out.println(firstNameWithSpace.trim()); //extra spaces

        System.out.println("Mercy \"is\" here");
        System.out.println(firstName.equals(otherName));
        System.out.println(firstName.equalsIgnoreCase(firstNameLower));
        System.out.println(firstName.contains("age"));

        //character array

    }
    // reversing string, palindrome

    //10 to 1
    public static void reverseNumber(){
        for (int i = 10; i >= 1; i--){
            System.out.println(i);
        }
    }

    public static String reverseString( String text){

        // not reversed
//        for (int i = 0; i < text.length(); i++){
//            System.out.println(text.charAt(i));;
//        }
//        return null;

        String result = "";
        for (int i = text.length() - 1; i >= 0; i--){  //text.length() - 1 - gives the last index of a String
            result += text.charAt(i);
        }
        return result;
    }

    public static String reverseStringBuilder( String text){

        StringBuilder stringBuilder = new StringBuilder(text);
        return stringBuilder.reverse().toString();
    }

    // a method to check if a text is a palindrome ( a word that remains same even after reverse)

    public static void isPalindrome(String text){

        String result = "";
        for (int i = text.length() - 1; i >= 0; i--){
            result += text.charAt(i);
        }

        if (text.equals(result)) System.out.printf("The word %s is a palindrome", text);
        else System.out.printf("The word %s is not a palindrome", text);
    }

    public static boolean palindromeChecker(String text){
        return reverseString(text).equalsIgnoreCase(text);
    }

    // palindrome checker with two point solution
    public static boolean palindromeCheckerWithTwoPointer(String text){
        int left = 0;
        int right = text.length() - 1;
        while (left < right){ //musa - 0 1 2 3, is 0 < 3 - yes, enters loop - but not equals so false.
            if (text.charAt(left) == text.charAt(right)){
                return false;
            }
            left++;
            right--;

            /**
             * (0,5) → m vs m
             * (1,4) → a vs a
             * (2,3) → l vs l*/
        }

        return false;
    }

    static void main(){
        System.out.println(palindromeCheckerWithTwoPointer("musa"));
//        System.out.println(reverseStringBuilder("DiSEP"));
//        stringManipulation();
//        sumOfTwoNumbers(4,6);
//        printMultiplicationTable(10);
//        doWhileLoopExercise();
//        isNumberEven(450);
//        System.out.println(isEven(45));
    }
}
