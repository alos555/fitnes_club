package com.example.fitnes_club.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fitnes_club.R;
import com.example.fitnes_club.model.Workout;
import java.util.List;

public class WorkoutAdapter extends RecyclerView.Adapter<WorkoutAdapter.VH> {

    public interface OnClick {
        void onClick(Workout w);
    }

    private final List<Workout> list;
    private final OnClick click;

    public WorkoutAdapter(List<Workout> list, OnClick click) {
        this.list = list;
        this.click = click;
    }

    public static class VH extends RecyclerView.ViewHolder {
        TextView title, meta;
        ImageView img;

        VH(View v) {
            super(v);
            title = v.findViewById(R.id.tvTitle);
            meta = v.findViewById(R.id.tvMeta);
            img = v.findViewById(R.id.imgWorkout);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_workout, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Workout w = list.get(position);
        h.title.setText(w.title);
        h.meta.setText(w.minutes + " мин · " + w.kcal + " ккал · " + w.level);
        h.img.setImageResource(w.img);
        h.itemView.setOnClickListener(x -> click.onClick(w));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}