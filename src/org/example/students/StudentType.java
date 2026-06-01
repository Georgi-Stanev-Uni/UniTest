package org.example.students;

public enum StudentType {
    WONDERKID("Вундеркинд"),
    FITNESS_MANIAC("Фитнес маниак"),
    LUCKY("Калитко");

    private final String displayName;

    StudentType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}