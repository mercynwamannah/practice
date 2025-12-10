package org.example.weekone.assessment;

public class ReplaceOccurrences {

    public static void main(String [] args){

        String sentence = "Java is a programming language and I am learning Java.";

        String updatedSentence = sentence.replaceAll("Java", "Python");

        System.out.println(updatedSentence);

    }
}
