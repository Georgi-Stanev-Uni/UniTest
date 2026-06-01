package org.example.students.decorators;

import org.example.students.Student;

public class FastWriting extends StudentDecorator {
    public FastWriting(Student student) {
        super(student);
    }

    @Override
    public String useAbilities() {
        return getName() + " използва бързопис.";
    }
}