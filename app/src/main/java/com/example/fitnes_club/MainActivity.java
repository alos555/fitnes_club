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

        // При первом запуске показываем экран входа БЕЗ нижней навигации
        if (savedInstanceState == null) {
            bottomNav.setVisibility(View.GONE);
            open(new LoginFragment(), false);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, 0);
            bottomNav.setPadding(0, 0, 0, bars.bottom);
            return insets;
        });
    }

    /** Переход в основное приложение после входа/регистрации */
    /** Переход в основное приложение после входа/регистрации */
    public void goToApp() {
        goToTab(R.id.nav_home);
    }

    /** Переключение на вкладку с очисткой истории назад */
    public void goToTab(int menuId) {
        getSupportFragmentManager().popBackStack(null,
                androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
        bottomNav.setVisibility(View.VISIBLE);
        bottomNav.setSelectedItemId(menuId);
    }

    public void open(Fragment f, boolean backStack) {
        var t = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, f);
        if (backStack) t.addToBackStack(null);
        t.commit();
    }
}