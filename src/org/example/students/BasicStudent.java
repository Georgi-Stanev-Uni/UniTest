package org.example.students;

import org.example.strategies.ArrivalStrategy;

public class BasicStudent implements Student {
    private final String name;
    private final StudentType type;
    private final ArrivalStrategy arrivalStrategy;

    public BasicStudent(String name, StudentType type, ArrivalStrategy arrivalStrategy) {
        this.name = name;
        this.type = type;
        this.arrivalStrategy = arrivalStrategy;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public StudentType getType() {
        return type;
    }

    @Override
    public String arrive() {
        return arrivalStrategy.arrive();
    }

    @Override
    public String useAbilities() {
        return name + " започва контролното без допълнителна суперсила.";
    }
}