package com.billeldamouche.trojangalactic.ui.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.databinding.FragmentMenuBinding;

/**
 * MenuFragment serves as the main menu for navigating to different sections of the app.
 * It provides buttons to access enemies, game story, survival tips, and how to play sections.
 */
public class MenuFragment extends Fragment {
    private FragmentMenuBinding binding;

    // Inflate the layout and set up click listeners
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMenuBinding.inflate(inflater, container, false);
        setupClickListeners();
        return binding.getRoot();
    }

    // Set up click listeners for each button to navigate to the corresponding fragment
    private void setupClickListeners() {
        // Enemies button - navigate to enemies fragment
        binding.enemiesButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_enemiesFragment);
        });

        // Game Story button - navigate to game story fragment
        binding.gameStoryButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_gameStoryFragment);
        });

        // Survival Tips button - navigate to survival tips fragment
        binding.survivalTipsButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_survivalTipsFragment);
        });

        // How To Play button - navigate to how to play fragment
        binding.howToPlayButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_menuFragment_to_howToPlayFragment);
        });

        // Back button - navigate back to welcome screen
        binding.backButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigateUp();
        });
    }

    // Clean up binding to avoid memory leaks
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
