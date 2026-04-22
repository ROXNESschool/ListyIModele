package org.example;

import javax.swing.*;
import java.util.List;

public class ShoppingListApp extends JFrame {
    private JTextField itemInput;
    private JPanel panel;
    private JButton addButton;
    private JList itemsList;
    private JButton deleteButton;
    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        setContentPane(panel);
        setTitle("Aplikacja");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);

        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(_ -> {
            String text = itemInput.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            }
        });

        deleteButton.addActionListener(_ -> {
            if (!itemsList.isSelectionEmpty()) {
                listModel.remove(itemsList.getSelectedIndex());
            }
        });
    }

    public static void main(String[] args) {
        new ShoppingListApp();
    }
}
