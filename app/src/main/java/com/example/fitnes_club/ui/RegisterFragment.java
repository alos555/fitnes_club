package com.example.fitnes_club.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.fitnes_club.MainActivity;
import com.example.fitnes_club.R;

public class RegisterFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_register, container, false);

        v.findViewById(R.id.btnBack).setOnClickListener(x ->
                getParentFragmentManager().popBackStack());

        v.findViewById(R.id.btnFile).setOnClickListener(x ->
                Toast.makeText(requireContext(), "Выбор фото добавим позже", Toast.LENGTH_SHORT).show());

        v.findViewById(R.id.btnRegister).setOnClickListener(x ->
                ((MainActivity) requireActivity()).goToApp());

        return v;
    }
}