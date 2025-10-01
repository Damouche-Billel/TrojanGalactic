package com.billeldamouche.trojangalactic.ui.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.billeldamouche.trojangalactic.databinding.FragmentMenuBinding;

public class MenuFragment extends Fragment {
    private FragmentMenuBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMenuBinding.inflate(inflater, container, false);
        setupClickListeners();
        return binding.getRoot();
    }

    private void setupClickListeners() {
        // Enemies button - navigate to enemies fragment (to be created)
        binding.enemiesButton.setOnClickListener(v -> {
            // TODO: Navigate to enemies fragment when created
            // Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_enemiesFragment);
        });

        // Game Story button - navigate to game story fragment (to be created)
        binding.gameStoryButton.setOnClickListener(v -> {
            // TODO: Navigate to game story fragment when created
            // Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_gameStoryFragment);
        });

        // Survival Tips button - navigate to survival tips fragment (to be created)
        binding.survivalTipsButton.setOnClickListener(v -> {
            // TODO: Navigate to survival tips fragment when created
            // Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_survivalTipsFragment);
        });

        // How To Play button - navigate to how to play fragment (to be created)
        binding.howToPlayButton.setOnClickListener(v -> {
            // TODO: Navigate to how to play fragment when created
            // Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_howToPlayFragment);
        });

        // Back button - navigate back to welcome screen
        binding.backButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigateUp();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
