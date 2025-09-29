package com.gcet.controller;

import com.gcet.dao.ExpenseDAO;
import com.gcet.model.Expense;
import com.gcet.view.ExpenseTrackerView;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ExpenseTrackerController {
    private final ExpenseTrackerView view;
    private final ExpenseDAO dao;
    private final List<Expense> expenses;

    public ExpenseTrackerController(ExpenseTrackerView view, ExpenseDAO dao) {
        this.view = view;
        this.dao = dao;
        this.expenses = dao.loadExpenses(); // Load existing expenses from file
        
        initView();
        initController();
    }

    // Populates the table with data from the file when the app starts.
    private void initView() {
        DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for (Expense expense : expenses) {
            view.getTableModel().addRow(new Object[]{
                expense.getDate().format(displayFormatter),
                expense.getCategory(),
                "Rs. " + expense.getAmount(),
                expense.getDescription()
            });
        }
    }

    // Sets up the event listeners for the buttons.
    private void initController() {
        view.getAddButton().addActionListener(e -> addExpense());
        view.getDeleteButton().addActionListener(e -> deleteExpense());
    }

    private void addExpense() {
        // 1. Get data from the view's input fields.
        String dateStr = view.getDateField().getText();
        String category = view.getCategoryField().getText();
        String amountStr = view.getAmountField().getText();
        String description = view.getDescriptionField().getText();

        // 2. Validate the input.
        if (category.isEmpty() || amountStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Category and Amount cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate date = LocalDate.parse(dateStr, inputFormatter);
            double amount = Double.parseDouble(amountStr);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(view, "Amount must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Create a new Expense object.
            Expense newExpense = new Expense(date, category, amount, description);

            // 4. Add the new expense to the list and the table.
            expenses.add(newExpense);
            view.getTableModel().addRow(new Object[]{date.format(inputFormatter), category, "Rs. " + amount, description});

            // 5. Save the updated list to the file.
            dao.saveExpenses(expenses);

            // 6. Clear the input fields for the next entry.
            clearInputFields();

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(view, "Invalid date format. Please use DD-MM-YYYY.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Invalid amount. Please enter a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteExpense() {
        int selectedRow = view.getExpenseTable().getSelectedRow();

        if (selectedRow != -1) { // -1 means no row is selected
            // Confirm before deleting
            int confirm = JOptionPane.showConfirmDialog(view, "Are you sure you want to delete this expense?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Remove from the list, table, and then save the changes.
                expenses.remove(selectedRow);
                view.getTableModel().removeRow(selectedRow);
                dao.saveExpenses(expenses);
            }
        } else {
            JOptionPane.showMessageDialog(view, "Please select an expense to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void clearInputFields() {
        view.getDateField().setText("");
        view.getCategoryField().setText("");
        view.getAmountField().setText("");
        view.getDescriptionField().setText("");
    }
}