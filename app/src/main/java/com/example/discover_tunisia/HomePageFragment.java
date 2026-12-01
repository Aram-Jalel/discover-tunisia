package com.example.discover_tunisia;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomePageFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);
        v.findViewById(R.id.btnHomePage).setOnClickListener(view -> {
            BottomNavigationView bnv = requireActivity().findViewById(R.id.bnv);
            bnv.setSelectedItemId(bnv.getMenu().getItem(1).getItemId());
        });

        TextView iconeTheme = v.findViewById(R.id.tvThemeIcon);
        iconeTheme.setText(ThemeHelper.estSombre(requireContext()) ? "\u2600\uFE0F" : "\uD83C\uDF19");
        v.findViewById(R.id.btnDarkMode).setOnClickListener(view ->
                ThemeHelper.basculer(requireContext()));
        return v;
    }

}