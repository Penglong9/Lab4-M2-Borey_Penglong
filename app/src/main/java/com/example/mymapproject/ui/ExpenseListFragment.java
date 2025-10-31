package com.example.mymapproject.ui;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mymapproject.R;
import com.example.mymapproject.data.ExpenseData;
import com.example.mymapproject.models.Expense;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

public class ExpenseListFragment extends Fragment {

    public ExpenseListFragment() { }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_expense_list, container, false);
        RecyclerView rv = root.findViewById(R.id.rvExpenses);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        List<Expense> items = ExpenseData.getExpenses();
        ExpenseAdapter adapter = new ExpenseAdapter(items);
        rv.setAdapter(adapter);
        return root;
    }
}
