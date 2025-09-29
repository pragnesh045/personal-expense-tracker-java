package com.gcet.dao;
import com.gcet.model.Expense;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {
     private static final String FILE_PATH = "expenses.csv";

    // This method reads the expenses.csv file line by line and creates a list of Expense objects.
    public List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        File file = new File(FILE_PATH);

        // Check if the file exists and is not empty before trying to read it
        if (!file.exists()) {
            return expenses; // Return empty list if no file
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) { // Ensure the line has all 4 parts
                    LocalDate date = LocalDate.parse(parts[0]);
                    String category = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String description = parts[3];
                    expenses.add(new Expense(date, category, amount, description));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading expenses from file: " + e.getMessage());
            // In a real app, you might show a pop-up error here.
        }
        return expenses;
    }

    // This method takes the current list of expenses and writes them to the expenses.csv file, overwriting it.
    public void saveExpenses(List<Expense> expenses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Expense expense : expenses) {
                writer.println(
                    expense.getDate() + "," +
                    expense.getCategory() + "," +
                    expense.getAmount() + "," +
                    expense.getDescription()
                );
            }
        } catch (IOException e) {
            System.err.println("Error saving expenses to file: " + e.getMessage());
        }
    }
}
