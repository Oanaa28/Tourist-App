package org.example;

public class Person {
    private String surname;
    private String name;
    private String role;
    private int age;
    private String email;
    public Person(String surname, String name, String role) {
        this.surname = surname;
        this.name = name;
        this.role = role;
    }
}

class Student extends Person {
    private String school;
    private int studyYear;
    public Student(String surname, String name, String role) {
        super(surname, name, role);
    }
}

class Professor extends Person implements Observer{
    private int experience;
    private String school;
    public Professor(String surname, String name, String role) {
        super(surname, name, role);
    }
}
