package com.example.fitnes_club.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.fitnes_club.R;

public class ScheduleFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        TextView tv = new TextView(requireContext());
        tv.setText("Расписание");
        tv.setTextSize(22);
        tv.setGravity(android.view.Gravity.CENTER);
        tv.setPadding(32, 32, 32, 32);
        return tv;
    }
}