package model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends Person {

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String getDescription() {
        return "Student: " + getFullName();
    }
}