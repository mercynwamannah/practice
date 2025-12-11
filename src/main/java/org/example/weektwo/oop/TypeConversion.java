package org.example.weektwo.oop;

public class TypeConversion {

    static void main() {
        int a = 20;
        int b = 10;
        System.out.println( (double) a/b);

        String text = "30";
        int textInt = Integer.parseInt(text);

        String aString = String.valueOf(a);
        System.out.println(aString + b);
        System.out.println(textInt + a); //30 + 20 - 50
        System.out.println(Double.valueOf(a));

        char letter = 'z';
        System.out.println((int) letter);

        String letterA = String.valueOf(a);
        System.out.println(letterA + b);
    }

}
