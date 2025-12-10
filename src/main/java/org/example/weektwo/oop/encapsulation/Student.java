package org.example.weektwo.oop.encapsulation;

//Classes and objects
public class Student {

    /** attributes or characteristics -> instance variables
    public String firstName;
    public String lastName;
    public String assignedClass;
    public String gender;
    public String email;
    public int age;
    */

    /** Encapsulate the attributes
     *Encapsulation - restrict access to instance variables and provide public methods to manipulate it.
     *With it, you can manipulate (access) the attributes in two ways - provide the data or extract the data i.e
     * setter and getter methods.
     *  -- Note: don't want instance variable to be public
     */

    private String firstName;
    private String lastName;
    private String assignedClass;
    private Gender gender;  //ENUM - gender
    private String email;
    private int age;

    //setter method -> create a method of void return type that uses a parameter to set the value of the instance variable
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    //getter method -> create a method of the data type return type
    public String getFirstName(){
        return this.firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getLastName(){
        return this.lastName;
    }

    public void setAssignedClass(String assignedClass) {
        this.assignedClass = assignedClass;
    }

    public String getAssignedClass() {
        return this.assignedClass;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Gender getGender() {
        return this.gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return this.email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void displayMessage(){
        System.out.printf("Student Name: %s %s\nAssigned Class: %s\nGender: %s\nEmail: %s\nAge: %s",
                firstName, lastName, assignedClass, gender, email, age);
    }

}

