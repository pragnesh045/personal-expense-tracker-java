package com.gcet.view;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class ExpenseTrackerView extends JFrame {
private JTable expenseTable;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private JButton deleteButton;
    private JTextField dateField;
    private JTextField categoryField;
    private JTextField amountField;
    private JTextField descriptionField;

    public ExpenseTrackerView() {
        setTitle("Personal Expense Tracker");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window on the screen

        // --- Table to display expenses ---
    String[] columnNames = {"Date (DD-MM-YYYY)", "Category", "Amount (Rs.)", "Description"};
        tableModel = new DefaultTableModel(columnNames, 0); // 0 initial rows
        expenseTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(expenseTable);

        // --- Panel for input fields and buttons ---
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        dateField = new JTextField();
        categoryField = new JTextField();
        amountField = new JTextField();
        descriptionField = new JTextField();
        addButton = new JButton("Add Expense");
        deleteButton = new JButton("Delete Selected Expense");

        // Add labels and fields to the form panel
    formPanel.add(new JLabel("Date (DD-MM-YYYY):"));
        formPanel.add(dateField);
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);
    formPanel.add(new JLabel("Amount (Rs.):"));
        formPanel.add(amountField);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);
        formPanel.add(addButton);
        formPanel.add(deleteButton);

        // --- Main layout ---
        // Adds padding around the main components
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(formPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // --- Getters ---
    // These methods allow the Controller to access the UI components.
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTable getExpenseTable() { return expenseTable; }
    public JButton getAddButton() { return addButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JTextField getDateField() { return dateField; }
    public JTextField getCategoryField() { return categoryField; }
    public JTextField getAmountField() { return amountField; }
    public JTextField getDescriptionField() { return descriptionField; }
}
