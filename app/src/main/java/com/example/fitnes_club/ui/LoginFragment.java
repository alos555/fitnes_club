package com.example.fitnes_club.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.example.fitnes_club.MainActivity;
import com.example.fitnes_club.R;

public class LoginFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_login, container, false);

        v.findViewById(R.id.btnLogin).setOnClickListener(x ->
                ((MainActivity) requireActivity()).goToApp());

        v.findViewById(R.id.tvRegister).setOnClickListener(x ->
                ((MainActivity) requireActivity()).open(new RegisterFragment(), true));

        return v;
    }
}