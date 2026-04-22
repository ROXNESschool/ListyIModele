package org.example;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ToDo extends JFrame {
    private JPanel panel;
    private JLabel infoText;
    private JList tasksList;
    private JLabel counterLabel;
    private JButton deleteButton;
    private JButton addButton;
    private JTextField taskField;
    private DefaultListModel<String> listModel;

    public ToDo() {
        setContentPane(panel);
        setTitle("Aplikacja");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);

        listModel = new DefaultListModel<>();
        tasksList.setModel(listModel);

        addButton.addActionListener(_ -> {
            String text = taskField.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                taskField.setText("");
                updateCounter();
            }
        });

        deleteButton.addActionListener(_ -> {
            if (!tasksList.isSelectionEmpty()) {
                listModel.remove(tasksList.getSelectedIndex());
                updateCounter();
            }else{
                JOptionPane.showMessageDialog(null, "Nic nie jest zaznaczone");
            }
        });

        tasksList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && !tasksList.isSelectionEmpty()) {
                    listModel.remove(tasksList.getSelectedIndex());
                    updateCounter();
                }
            }
        });
    }

    private void updateCounter() {
        counterLabel.setText("Licznik zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        new ToDo();
    }
}
