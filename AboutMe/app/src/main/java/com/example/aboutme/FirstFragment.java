package com.example.aboutme;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class FirstFragment extends Fragment {
    public FirstFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_first, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Button hobbiesBtn = view.findViewById(R.id.button_hobbies);
        Button contactBtn = view.findViewById(R.id.button_contact);

        hobbiesBtn.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_firstFragment_to_secondFragment)
        );

        contactBtn.setOnClickListener(v -> {
            Toast.makeText(getContext(), getString(R.string.going_to_contact), Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigate(R.id.action_firstFragment_to_thirdFragment);
        });
    }
}