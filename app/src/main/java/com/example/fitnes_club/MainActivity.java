package com.example.fitnes_club;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.example.fitnes_club.ui.*;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) open(new HomeFragment(), false);
            else if (id == R.id.nav_catalog) open(new CatalogFragment(), false);
            else if (id == R.id.nav_schedule) open(new ScheduleFragment(), false);
            else if (id == R.id.nav_profile) open(new ProfileFragment(), false);
            return true;
        });

        // При первом запуске показываем главную
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_home);
        }

        // Edge-to-Edge отступы
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            bottomNav.setPadding(bars.left, 0, bars.right, bars.bottom);
            return insets;
        });
    }

    public void open(Fragment f, boolean backStack) {
        var t = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, f);
        if (backStack) t.addToBackStack(null);
        t.commit();
    }
}