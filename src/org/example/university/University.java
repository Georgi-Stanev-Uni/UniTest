package org.example.university;

import org.example.students.Student;
import org.example.tasks.ExamTask;
import org.example.tasks.TaskFactory;

public class University {
    private static University instance;

    private University() {
    }

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }

        return instance;
    }

    public String conductExam(Student student) {
        StringBuilder result = new StringBuilder();

        result.append("Студентът ")
                .append(student.getName())
                .append(" пристига в университета.\n");

        result.append(student.arrive()).append("\n");

        ExamTask task = TaskFactory.createTask(student.getType());

        result.append("Системата разпознава типа студент: ")
                .append(student.getType().getDisplayName())
                .append("\n");

        result.append("Получена задача: ")
                .append(task.getDescription())
                .append("\n");

        result.append(student.useAbilities()).append("\n");

        result.append("Контролното за ")
                .append(student.getName())
                .append(" приключи.\n");

        return result.toString();
    }
}