package com.example.mymapproject.ui;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mymapproject.ExpenseDetailActivity;
import com.example.mymapproject.R;
import com.example.mymapproject.models.Expense;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.Holder> {

    private final List<Expense> list;

    public ExpenseAdapter(List<Expense> list) {
        this.list = list;
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(Holder holder, int position) {
        Expense e = list.get(position);
        holder.tvAmount.setText("Amount: " + e.getAmount());
        holder.tvCurrency.setText("Currency: " + e.getCurrency());
        holder.tvCategory.setText("Category: " + e.getCategory());
        holder.tvDate.setText("Created Date: " + e.getDate());
        holder.tvRemark.setText(e.getRemark());

        holder.itemView.setOnClickListener(v -> {
            // pass only expense id to detail activity
            Intent intent = new Intent(v.getContext(), ExpenseDetailActivity.class);
            intent.putExtra("expense_id", e.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        TextView tvAmount, tvCurrency, tvCategory, tvDate, tvRemark;
        Holder(View itemView) {
            super(itemView);
            tvAmount = itemView.findViewById(R.id.tvItemAmount);
            tvCurrency = itemView.findViewById(R.id.tvItemCurrency);
            tvCategory = itemView.findViewById(R.id.tvItemCategory);
            tvDate = itemView.findViewById(R.id.tvItemDate);
            tvRemark = itemView.findViewById(R.id.tvItemRemark);
        }
    }
}
