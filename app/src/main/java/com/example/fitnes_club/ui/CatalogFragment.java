package com.example.fitnes_club.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fitnes_club.MainActivity;
import com.example.fitnes_club.R;
import com.example.fitnes_club.adapter.WorkoutAdapter;
import com.example.fitnes_club.model.Workout;
import java.util.ArrayList;
import java.util.List;

public class CatalogFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_catalog, container, false);

        List<Workout> list = new ArrayList<>();
        list.add(new Workout("Йога для начинающих", 60, 250, R.drawable.img_yoga, "Лёгкая"));
        list.add(new Workout("Силовая тренировка", 45, 400, R.drawable.img_strength, "Средняя"));
        list.add(new Workout("Кардио-интервал", 30, 350, R.drawable.img_cardio, "Высокая"));

        RecyclerView rv = v.findViewById(R.id.rvWorkouts);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(new WorkoutAdapter(list, w -> {
            Bundle b = new Bundle();
            b.putString("title", w.title);
            b.putInt("min", w.minutes);
            b.putInt("kcal", w.kcal);
            b.putInt("img", w.img);
            DetailsFragment d = new DetailsFragment();
            d.setArguments(b);
            ((MainActivity) requireActivity()).open(d, true);
        }));

        return v;
    }
}