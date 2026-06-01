package org.example.students.decorators;

import org.example.students.Student;

public class Telepathy extends StudentDecorator {
    public Telepathy(Student student) {
        super(student);
    }

    @Override
    public String useAbilities() {
        return getName() + " използва телепатия.";
    }
}