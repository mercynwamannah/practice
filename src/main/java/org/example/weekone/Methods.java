package org.example.weekone;

public class Methods {

    public static void displayMessage(String name){ // name is method paramter
        System.out.printf("Hello %s! you are welcome to our class.", name);
    }

    //method overloading - same name and different method signatures ( return type and parameters)
    //NOTE: It doesn't affect the method return type
    public static double area(double radius){ // one parameter
        return Math.PI * Math.pow(radius, 2);
    }

    public static double area(int radius){ // different data type in parameter
        return Math.PI * Math.pow(radius, 2);
    }
//
//    public static int area(int length, int width){ // two parameters
//        return length * width;
//    }   FAILS

    public static double area(int length, int width){ // two parameters
        return length * width;
    }

    public static int maximumFinder(int firstNumber, int secondNumber, int thirdNumber){
        int largest = firstNumber;
        if (secondNumber > largest){ // first - 3 as largest, 6 > 3, true etc
            largest = secondNumber;
        }
        if (thirdNumber > largest){
            largest = thirdNumber;
        }
        return largest;
    }

    public static int minimumFinder(int firstNumber, int secondNumber, int thirdNumber){ //exercise
        int smallest = Integer.MAX_VALUE;
        if (firstNumber < smallest){  // 4 < 200k+ - true
            smallest = firstNumber;
        }
        if (secondNumber < smallest){ // 5 < 4 - false
            smallest = secondNumber;
        }
        if (thirdNumber < smallest){ // 2 < 4 - true
            smallest = thirdNumber;
        }
        return smallest;
    }

    public static double maximumFinder(double firstNumber, double secondNumber, double thirdNumber){ //exercise
        double largest = Math.max(firstNumber, secondNumber);
        largest = Math.max(largest, thirdNumber);
        return largest;
    }

    public static double minimumFinder(double firstNumber, double secondNumber, double thirdNumber){ //exercise
        double smallest = Math.min(firstNumber, secondNumber);
        smallest = Math.min(smallest, thirdNumber);
        return smallest;
    }


    static void main(){

        double result = minimumFinder(60, 20, 90);
        System.out.println("The smallest number is: " + result);


//        displayMessage("Mercy"); // method argument - the value passed to the method

//        int maxResult = maximumFinder(4, 5, 6);
//        System.out.println("The largest number is: " + maxResult);

//        int minResult = minimumFinder(4,5,2);
//        System.out.println("The smallest number is: " + minResult);

//        double result = maximumFinder(4.3, 8.7, 4);
//        System.out.println("The largest number is: " + result);
    }
}
