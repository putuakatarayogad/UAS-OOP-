package model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("STAFF")
public class Staff extends Person {

    @Override
    public String getRole() {
        return "Staff";
    }

    @Override
    public String getDescription() {
        return "Staff: " + getFullName();
    }
}