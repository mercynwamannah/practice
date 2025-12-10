package org.example.weekone;

public class SecondAssignment {

    static void main(){

        /*
        Assignment - 3/12/25

        (“The Twelve Days of Christmas” Song) Write an application that uses repetition
        and switch statements to print the song “The Twelve Days of Christmas.”
        One switch statement should be used to print the day (“first,” “second,” and so on).
        A separate switch statement should be used to print the remainder of each verse.

        - For loop and if/else statements
        */

        System.out.println("The Twelve Days of Christmas\n");

        for (int i = 1; i <= 12; i++){

            String day;
            if (i == 1) day = "first";
            else if (i == 2) day = "second";  //instead of declaring day string, just do sout "second" without day
            else if (i == 3) day = "third";
            else if (i == 4) day = "fourth";
            else if (i == 5) day = "fifth";
            else if (i == 6) day = "sixth";
            else if (i == 7) day = "seventh";
            else if (i == 8) day = "eighth";
            else if (i == 9) day = "ninth";
            else if (i == 10) day = "tenth";
            else if (i == 11) day = "eleventh";
            else day = "twelfth";

            System.out.printf("On the %s day of Christmas my true love sent to me\n", day);

            for (int j = i; j >= 1; j--){  //i - current day, j - current gift

                if (j == 12) System.out.println("twelve drummers drumming,"); // on day 12, j is 12, 11,10...
                else if (j == 11) System.out.println("eleven pipers piping,");
                else if (j == 10) System.out.println("ten lords a-leaping,");
                else if (j == 9)  System.out.println("nine ladies dancing,");
                else if (j == 8)  System.out.println("eight maids a-milking,");
                else if (j == 7)  System.out.println("seven swans a-swimming,");
                else if (j == 6)  System.out.println("six geese a-laying,");
                else if (j == 5)  System.out.println("five gold rings,");
                else if (j == 4)  System.out.println("four calling birds,");
                else if (j == 3)  System.out.println("three French hens,");
                else if (j == 2)  System.out.println("two turtle doves,"); // i == 2
                else if (j == 1) { // on day 1, j is just 1
                    if (i == 1)
                        System.out.println("a partridge in a pear tree.");
                    else
                        System.out.println("and a partridge in a pear tree.");
                }
            }

            // or don't use a loop - can be if (i >=3) and down, no introduction of new variable (precious)
            System.out.println();
        }
    }
}
