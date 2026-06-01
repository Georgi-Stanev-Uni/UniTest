package org.example.students.decorators;

import org.example.students.Student;
import org.example.students.StudentType;

public abstract class StudentDecorator implements Student {
    protected final Student student;

    protected StudentDecorator(Student student) {
        this.student = student;
    }

    @Override
    public String getName() {
        return student.getName();
    }

    @Override
    public StudentType getType() {
        return student.getType();
    }

    @Override
    public String arrive() {
        return student.arrive();
    }

    @Override
    public String useAbilities() {
        return student.useAbilities();
    }
}