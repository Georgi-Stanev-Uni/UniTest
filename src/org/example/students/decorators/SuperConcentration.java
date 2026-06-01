package org.example.students.decorators;

import org.example.students.Student;

public class SuperConcentration extends StudentDecorator {
    public SuperConcentration(Student student) {
        super(student);
    }

    @Override
    public String useAbilities() {
        return getName() + " използва свръхконцентрация.";
    }
}