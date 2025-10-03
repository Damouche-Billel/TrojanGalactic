package com.billeldamouche.trojangalactic.ui.welcome;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.databinding.FragmentWelcomeBinding;

/**
 * WelcomeFragment serves as the entry point of the app, providing a welcome screen
 * with a button to begin the briefing and navigate to the main menu.
 */
public class WelcomeFragment extends Fragment {
    private FragmentWelcomeBinding binding;

    // Inflate the layout and set up click listeners
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentWelcomeBinding.inflate(inflater, container, false);
        setupClickListeners();
        return binding.getRoot();
    }

    // Set up click listener for the Begin Briefing button to navigate to the menu fragment
    private void setupClickListeners() {
        // Begin Briefing button - navigate to menu
        binding.beginBriefingButton.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_welcomeFragment_to_menuFragment);
        });
    }

    // Clean up binding to avoid memory leaks
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
