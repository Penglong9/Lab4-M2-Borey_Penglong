package com.example.mymapproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Request code for startActivityForResult
    public static final int REQUEST_ADD_EXPENSE = 1001;

    // Keys for extras (use the same keys in AddExpenseActivity and ExpenseDetailActivity)
    public static final String EXTRA_AMOUNT = "extra_amount";
    public static final String EXTRA_CURRENCY = "extra_currency";
    public static final String EXTRA_CATEGORY = "extra_category";
    public static final String EXTRA_REMARK = "extra_remark";
    public static final String EXTRA_DATE = "extra_date";

    // UI
    private TextView tvLastExpense;
    private Button btnAddNew;
    private Button btnViewDetail;

    // store the latest expense fields so we can pass to detail screen
    private String lastAmount = "0";
    private String lastCurrency = "";
    private String lastCategory = "";
    private String lastRemark = "";
    private String lastDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Keep your insets behavior
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // --- find views (IDs must match those in activity_main.xml you already updated) ---
        tvLastExpense = findViewById(R.id.tvLastExpense);
        btnAddNew = findViewById(R.id.btnAddNew);
        btnViewDetail = findViewById(R.id.btnViewDetail);

        // initial state per lab: View Detail disabled until an expense exists
        btnViewDetail.setEnabled(false);
        tvLastExpense.setText("My last expense was 0");

        // Launch AddExpenseActivity and wait for result
        btnAddNew.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddExpenseActivity.class);
            startActivityForResult(intent, REQUEST_ADD_EXPENSE);
        });

        // Open ExpenseDetailActivity with the last saved values
        btnViewDetail.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ExpenseDetailActivity.class);
            intent.putExtra(EXTRA_AMOUNT, lastAmount);
            intent.putExtra(EXTRA_CURRENCY, lastCurrency);
            intent.putExtra(EXTRA_CATEGORY, lastCategory);
            intent.putExtra(EXTRA_REMARK, lastRemark);
            intent.putExtra(EXTRA_DATE, lastDate);
            startActivity(intent);
        });
    }

    // Handle returned data from AddExpenseActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ADD_EXPENSE && resultCode == RESULT_OK && data != null) {
            // Extract returned extras (same keys used in AddExpenseActivity when calling setResult)
            String amount = data.getStringExtra(EXTRA_AMOUNT);
            String currency = data.getStringExtra(EXTRA_CURRENCY);
            String category = data.getStringExtra(EXTRA_CATEGORY);
            String remark = data.getStringExtra(EXTRA_REMARK);
            String date = data.getStringExtra(EXTRA_DATE);

            // Fallbacks if null
            if (amount == null) amount = "0";
            if (currency == null) currency = "";
            if (category == null) category = "";
            if (remark == null) remark = "";
            if (date == null) date = "";

            // store latest values for detail screen
            lastAmount = amount;
            lastCurrency = currency;
            lastCategory = category;
            lastRemark = remark;
            lastDate = date;

            // update UI
            String display = "My last expense was " + lastAmount;
            if (!lastCurrency.isEmpty()) display += " " + lastCurrency;
            tvLastExpense.setText(display);

            // enable View Detail button now that we have an expense
            btnViewDetail.setEnabled(true);
        }
    }
}
