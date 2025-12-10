package org.example.weektwo.oop.encapsulation;

public class StudentTest {

    static void main() {

        Student student1 = new Student();

        student1.setFirstName("Mercy");
        student1.setLastName("Nwamannah");
        student1.setAssignedClass("SS1");
        student1.setGender(Gender.FEMALE);
        student1.setEmail("mercy@gmail.com");
        student1.setAge(23);

        student1.displayMessage();

        /*
        Notice - how it is flagged -> it is now private!
        Student student2 = new Student();
        student2.firstName = "Blessing";
        student2.lastName = "Wopurum";
        student2.assignedClass = "SS2";
        student2.gender = "female";
        student2.email = "blessing@gmail.com";
        student2.age = 23;

        System.out.printf("Student name: %s %s \n", student2.firstName, student2.lastName);
        */

    }
}
