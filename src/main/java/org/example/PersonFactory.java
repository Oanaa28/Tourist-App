package org.example;

public class PersonFactory {
    public Person createPerson(String type, String surname, String name, String role) {
        if (type.equalsIgnoreCase("student")) {
            return new Student(surname, name, role);
        } else if (type.equalsIgnoreCase("professor")) {
            return new Professor(surname, name, role);
        } else {
            throw new IllegalArgumentException("Tip de persoana invalid: " + type);
        }
    }
}
