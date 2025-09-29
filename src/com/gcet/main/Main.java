package com.gcet.main;

import com.gcet.controller.ExpenseTrackerController;
import com.gcet.dao.ExpenseDAO;
import com.gcet.view.ExpenseTrackerView;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Swing applications should be run on the Event Dispatch Thread (EDT) for thread safety.
        // SwingUtilities.invokeLater handles this for us.
        SwingUtilities.invokeLater(() -> {
            // 1. Create the components
            ExpenseTrackerView view = new ExpenseTrackerView();
            ExpenseDAO dao = new ExpenseDAO();
            
            // 2. Create the controller and link the view and dao
            ExpenseTrackerController controller = new ExpenseTrackerController(view, dao);
            
            // 3. Make the application window visible
            view.setVisible(true);
        });
    }
}