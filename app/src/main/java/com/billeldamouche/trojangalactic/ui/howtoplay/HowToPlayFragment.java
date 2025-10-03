package com.billeldamouche.trojangalactic.ui.howtoplay;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.billeldamouche.trojangalactic.R;
import com.google.android.material.button.MaterialButton;

public class HowToPlayFragment extends Fragment {
    private MaterialButton backButton;

    // Implementation of Fragment lifecycle methods
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_how_to_play, container, false);
    }

    // Populate views with data once the view is created
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        setupBackButton();
    }

    // Initialize UI components
    private void initializeViews(View view) {
        backButton = view.findViewById(R.id.back_button);
    }

    // Setup back button to navigate up in the navigation stack
    private void setupBackButton() {
        backButton.setOnClickListener(v ->
            Navigation.findNavController(v).navigateUp()
        );
    }
}
