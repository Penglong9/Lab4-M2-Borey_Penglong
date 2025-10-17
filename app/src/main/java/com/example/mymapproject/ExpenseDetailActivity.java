package com.example.mymapproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ExpenseDetailActivity extends AppCompatActivity {
    private TextView tvAmount, tvCurrency, tvCategory, tvRemark, tvDate;
    private Button btnAddNew, btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense_detail);

        tvAmount = findViewById(R.id.tvAmount);
        tvCurrency = findViewById(R.id.tvCurrency);
        tvCategory = findViewById(R.id.tvCategory);
        tvRemark = findViewById(R.id.tvRemark);
        tvDate = findViewById(R.id.tvDate);

        btnAddNew = findViewById(R.id.btnAddNew);
        btnBackHome = findViewById(R.id.btnBackHome);

        Intent intent = getIntent();
        String amount = intent.getStringExtra(MainActivity.EXTRA_AMOUNT);
        String currency = intent.getStringExtra(MainActivity.EXTRA_CURRENCY);
        String category = intent.getStringExtra(MainActivity.EXTRA_CATEGORY);
        String remark = intent.getStringExtra(MainActivity.EXTRA_REMARK);
        String date = intent.getStringExtra(MainActivity.EXTRA_DATE);

        tvAmount.setText("Amount: " + (amount == null ? "" : amount));
        tvCurrency.setText("Currency: " + (currency == null ? "" : currency));
        tvCategory.setText("Category: " + (category == null ? "" : category));
        tvRemark.setText("Remark: " + (remark == null ? "" : remark));
        tvDate.setText("Created Date: " + (date == null ? "" : date));

        btnBackHome.setOnClickListener(v -> finish()); // simple back

        btnAddNew.setOnClickListener(v -> {
            Intent i = new Intent(ExpenseDetailActivity.this, AddExpenseActivity.class);
            startActivity(i);
            finish(); // close detail to follow the lab flow
        });
    }
}
