package com.example.mymapproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mymapproject.data.ExpenseData;
import com.example.mymapproject.models.Expense;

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

        String id = getIntent().getStringExtra("expense_id");
        Expense e = null;
        if (id != null) {
            e = ExpenseData.findById(id);
        }

        if (e != null) {
            tvAmount.setText("Amount: " + e.getAmount());
            tvCurrency.setText("Currency: " + e.getCurrency());
            tvCategory.setText("Category: " + e.getCategory());
            tvRemark.setText("Remark: " + e.getRemark());
            tvDate.setText("Created Date: " + e.getDate());
        } else {
            tvAmount.setText("Expense not found");
        }

        btnBackHome.setOnClickListener(v -> finish());

        btnAddNew.setOnClickListener(v -> {
            // open AddExpenseActivity if you still want activity form, or open fragment instead
            finish();
        });
    }
}
