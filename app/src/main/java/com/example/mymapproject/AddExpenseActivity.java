package com.example.mymapproject;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {
    private EditText etAmount, etRemark, etDate;
    private Spinner spinnerCurrency, spinnerCategory;
    private Button btnAddExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        LinearLayout root = findViewById(R.id.addExpenseRoot); // see note below
        if (root == null) {
            // fallback to the content view's first child
            ViewGroup vg = (ViewGroup) findViewById(android.R.id.content);
            root = (LinearLayout) vg.getChildAt(0);
        }


        etAmount = findViewById(R.id.etAmount);
        etRemark = findViewById(R.id.etRemark);
        etDate = findViewById(R.id.etDate);
        spinnerCurrency = findViewById(R.id.spinnerCurrency);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnAddExpense = findViewById(R.id.btnAddExpense);

        // Example: populate spinners programmatically or via arrays.xml
        ArrayAdapter<CharSequence> currencyAdapter =
                ArrayAdapter.createFromResource(this, R.array.currencies, android.R.layout.simple_spinner_item);
        currencyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurrency.setAdapter(currencyAdapter);

        ArrayAdapter<CharSequence> categoryAdapter =
                ArrayAdapter.createFromResource(this, R.array.categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        // show date picker when clicking date EditText
        etDate.setOnClickListener(v -> showDatePicker());

        EditText finalEtAmount = etAmount;
        btnAddExpense.setOnClickListener(v -> {
            String amount = finalEtAmount.getText().toString().trim();
            String currency = spinnerCurrency.getSelectedItem().toString();
            String category = spinnerCategory.getSelectedItem().toString();
            String remark = etRemark.getText().toString().trim();
            String date = etDate.getText().toString().trim();

            // simple validation
            if(amount.isEmpty()){
                finalEtAmount.setError("Enter amount");
                return;
            }

            Intent result = new Intent();
            result.putExtra(MainActivity.EXTRA_AMOUNT, amount);
            result.putExtra(MainActivity.EXTRA_CURRENCY, currency);
            result.putExtra(MainActivity.EXTRA_CATEGORY, category);
            result.putExtra(MainActivity.EXTRA_REMARK, remark);
            result.putExtra(MainActivity.EXTRA_DATE, date);

            setResult(RESULT_OK, result);
            finish(); // returns to MainActivity and triggers onActivityResult
        });
    }

    private void showDatePicker(){
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dpd = new DatePickerDialog(this, (view, y, m, d) -> {
            String dateStr = String.format(Locale.getDefault(), "%02d/%02d/%04d", d, m+1, y);
            etDate.setText(dateStr);
        }, year, month, day);
        dpd.show();
    }
}

