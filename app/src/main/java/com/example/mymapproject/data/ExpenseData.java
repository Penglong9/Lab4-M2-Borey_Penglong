package com.example.mymapproject.data;

import com.example.mymapproject.models.Expense;
import java.util.ArrayList;
import java.util.List;

public class ExpenseData {
    private static final List<Expense> EXPENSES = new ArrayList<>();

    static {
        // dummy data
        EXPENSES.add(new Expense("4.50", "USD", "Food", "Coffee", "2025-10-01"));
        EXPENSES.add(new Expense("12.00", "USD", "Transport", "Taxi", "2025-10-02"));
        EXPENSES.add(new Expense("3.20", "USD", "Snack", "Bread", "2025-10-03"));
    }

    public static List<Expense> getExpenses() {
        return EXPENSES;
    }

    public static Expense findById(String id) {
        for (Expense e : EXPENSES) if (e.getId().equals(id)) return e;
        return null;
    }

    // option: method to add an expense if you later want Add form to save
    public static void addExpense(Expense e) {
        EXPENSES.add(0, e); // add to top
    }
}
