package model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("LECTURER")
public class Lecturer extends Person {

    @Override
    public String getRole() {
        return "Lecturer";
    }

    @Override
    public String getDescription() {
        return "Lecturer: " + getFullName();
    }
}