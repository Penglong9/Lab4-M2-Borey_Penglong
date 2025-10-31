package com.example.mymapproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mymapproject.ui.AddExpenseFragment;
import com.example.mymapproject.ui.ExpenseListFragment;
import com.example.mymapproject.ui.HomeFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.fragment.app.Fragment;
import com.example.mymapproject.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView nav = findViewById(R.id.bottom_navigation);

        // load HomeFragment by default
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }

        nav.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            int id = item.getItemId();

            // Use if/else instead of switch to avoid "constant expression required"
            if (id == R.id.nav_home) {
                selected = new HomeFragment();
            } else if (id == R.id.nav_add) {
                selected = new AddExpenseFragment();
            } else if (id == R.id.nav_list) {
                selected = new ExpenseListFragment();
            }

            if (selected != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, selected)
                        .commit();
                return true;
            }
            return false;
        });
    }
}
