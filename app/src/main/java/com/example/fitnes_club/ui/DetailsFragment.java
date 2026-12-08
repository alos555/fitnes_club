package com.example.fitnes_club.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.fitnes_club.MainActivity;
import com.example.fitnes_club.R;

public class DetailsFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_details, container, false);

        Bundle b = getArguments();
        String title = b != null ? b.getString("title", "") : "";
        int min = b != null ? b.getInt("min", 0) : 0;
        int kcal = b != null ? b.getInt("kcal", 0) : 0;
        int img = b != null ? b.getInt("img", R.drawable.img_yoga) : R.drawable.img_yoga;

        ((TextView) v.findViewById(R.id.tvTitle)).setText(title);
        ((TextView) v.findViewById(R.id.tvMeta)).setText(min + " мин · " + kcal + " ккал");
        ((ImageView) v.findViewById(R.id.imgPhoto)).setImageResource(img);

        v.findViewById(R.id.btnBack).setOnClickListener(x ->
                getParentFragmentManager().popBackStack());

        v.findViewById(R.id.btnSchedule).setOnClickListener(x ->
                ((MainActivity) requireActivity()).goToTab(R.id.nav_schedule));

        return v;
    }
}