package org.example.tasks;

import org.example.students.StudentType;

public class TaskFactory {
    public static ExamTask createTask(StudentType studentType) {
        return switch (studentType) {
            case WONDERKID -> new FunTask();
            case FITNESS_MANIAC -> new ConfusingTask();
            case LUCKY -> new EasyTask();
        };
    }
}