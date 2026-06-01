package org.example.ui;

import org.example.strategies.ArrivalStrategy;
import org.example.strategies.RunningAndJumpingStrategy;
import org.example.strategies.SleepingInBusStrategy;
import org.example.strategies.TeleportationStrategy;
import org.example.students.BasicStudent;
import org.example.students.Student;
import org.example.students.StudentType;
import org.example.students.decorators.FastWriting;
import org.example.students.decorators.SuperConcentration;
import org.example.students.decorators.Telepathy;
import org.example.university.University;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Random;

public class ExamFrame extends JFrame {
    private final JTextField nameField;
    private final JComboBox<StudentType> studentTypeBox;
    private final JComboBox<String> arrivalStrategyBox;
    private final JCheckBox randomPowerBox;
    private final JTextArea resultArea;
    private final Random random;

    public ExamFrame() {
        setTitle("University Exam Simulator");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        random = new Random();

        nameField = new JTextField();

        studentTypeBox = new JComboBox<>(StudentType.values());

        arrivalStrategyBox = new JComboBox<>(new String[]{
                "Тичане с подскачане",
                "Телепортация",
                "Спане в автобус"
        });

        randomPowerBox = new JCheckBox("Получи случайна суперсила");

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        JButton startButton = new JButton("Проведи контролното");
        JButton clearButton = new JButton("Изчисти");

        startButton.addActionListener(e -> conductExam());
        clearButton.addActionListener(e -> resultArea.setText(""));

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        formPanel.add(new JLabel("Име на студент:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Тип студент:"));
        formPanel.add(studentTypeBox);

        formPanel.add(new JLabel("Начин на пристигане:"));
        formPanel.add(arrivalStrategyBox);

        formPanel.add(new JLabel("Суперсила:"));
        formPanel.add(randomPowerBox);

        formPanel.add(startButton);
        formPanel.add(clearButton);

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
    }

    private void conductExam() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Моля въведи име на студент.");
            return;
        }

        StudentType studentType = (StudentType) studentTypeBox.getSelectedItem();
        ArrivalStrategy arrivalStrategy = createArrivalStrategy();

        Student student = new BasicStudent(name, studentType, arrivalStrategy);

        if (randomPowerBox.isSelected()) {
            student = addRandomDecorator(student);
        }

        University university = University.getInstance();
        String result = university.conductExam(student);

        resultArea.append(result);
        resultArea.append("\n------------------------------\n");
    }

    private Student addRandomDecorator(Student student) {
        int randomPower = random.nextInt(3);

        return switch (randomPower) {
            case 0 -> new SuperConcentration(student);
            case 1 -> new FastWriting(student);
            case 2 -> new Telepathy(student);
            default -> student;
        };
    }

    private ArrivalStrategy createArrivalStrategy() {
        String selectedStrategy = (String) arrivalStrategyBox.getSelectedItem();

        return switch (selectedStrategy) {
            case "Тичане с подскачане" -> new RunningAndJumpingStrategy();
            case "Телепортация" -> new TeleportationStrategy();
            case "Спане в автобус" -> new SleepingInBusStrategy();
            default -> new RunningAndJumpingStrategy();
        };
    }
}