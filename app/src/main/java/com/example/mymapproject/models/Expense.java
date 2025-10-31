package com.example.mymapproject.models;

import java.util.UUID;

public class Expense {
    private String id;
    private String amount;
    private String currency;
    private String category;
    private String remark;
    private String date;

    public Expense(String amount, String currency, String category, String remark, String date) {
        this.id = UUID.randomUUID().toString();
        this.amount = amount;
        this.currency = currency;
        this.category = category;
        this.remark = remark;
        this.date = date;
    }

    // getters
    public String getId() { return id; }
    public String getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getCategory() { return category; }
    public String getRemark() { return remark; }
    public String getDate() { return date; }
}
