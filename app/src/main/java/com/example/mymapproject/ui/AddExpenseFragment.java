package com.example.mymapproject.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.mymapproject.R;
import com.example.mymapproject.data.ExpenseData;
import com.example.mymapproject.models.Expense;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Fragment for adding a new expense.
 * Replaces the old AddExpenseActivity (Lab 4 version).
 */
public class AddExpenseFragment extends Fragment {

    private EditText etAmount, etCurrency, etCategory, etRemark, etDate;
    private Button btnSave, btnCancel;

    public AddExpenseFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_add_expense, container, false);

        // Initialize views
        etAmount = root.findViewById(R.id.etAmount);
        etCurrency = root.findViewById(R.id.etCurrency);
        etCategory = root.findViewById(R.id.etCategory);
        etRemark = root.findViewById(R.id.etRemark);
        etDate = root.findViewById(R.id.etDate);
        btnSave = root.findViewById(R.id.btnSaveExpense);
        btnCancel = root.findViewById(R.id.btnCancelExpense);

        btnSave.setOnClickListener(v -> saveExpense());
        btnCancel.setOnClickListener(v -> {
            // Clear the form
            etAmount.setText("");
            etCurrency.setText("");
            etCategory.setText("");
            etRemark.setText("");
            etDate.setText("");
            Toast.makeText(requireContext(), "Cancelled", Toast.LENGTH_SHORT).show();
        });

        return root;
    }

    /**
     * Handles form validation, saves expense to ExpenseData, and navigates to the list.
     */
    private void saveExpense() {
        String amount = etAmount.getText().toString().trim();
        String currency = etCurrency.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        String remark = etRemark.getText().toString().trim();
        String date = etDate.getText().toString().trim();

        if (TextUtils.isEmpty(amount)) {
            etAmount.setError("Amount required");
            return;
        }
        if (TextUtils.isEmpty(currency)) currency = "USD";
        if (TextUtils.isEmpty(category)) category = "Other";
        if (TextUtils.isEmpty(date)) {
            date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        }

        // Create new expense and add to static list
        Expense expense = new Expense(amount, currency, category, remark, date);
        ExpenseData.addExpense(expense);

        // Notify user
        Toast.makeText(requireContext(), "Expense added successfully!", Toast.LENGTH_SHORT).show();

        // Clear the form
        etAmount.setText("");
        etCurrency.setText("");
        etCategory.setText("");
        etRemark.setText("");
        etDate.setText("");

        // ---- AUTO-SWITCH to Expenses list ----
        View navView = requireActivity().findViewById(R.id.bottom_navigation);
        if (navView instanceof BottomNavigationView) {
            ((BottomNavigationView) navView).setSelectedItemId(R.id.nav_list);
        } else {
            // Fallback: manually replace fragment if BottomNavigationView not found
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new ExpenseListFragment())
                    .commit();
        }
    }
}
