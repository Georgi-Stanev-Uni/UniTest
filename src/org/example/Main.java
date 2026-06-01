package org.example;

import org.example.ui.ExamFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ExamFrame frame = new ExamFrame();
            frame.setVisible(true);
        });
    }
}