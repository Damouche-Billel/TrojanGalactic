package com.billeldamouche.trojangalactic.ui.tips;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.tips.TipCategory;
import com.billeldamouche.trojangalactic.tips.TipManager;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

/**
 * Fragment to display survival tips in the game.
 * Includes filtering options by tip categories.
 */
public class SurvivalTipsFragment extends Fragment {
    private RecyclerView tipsRecyclerView;
    private TipAdapter tipAdapter;
    private TipManager tipManager;
    private MaterialButton backButton;
    private MaterialButton filterAll, filterStealth, filterPuzzle,
                          filterMovement, filterTiming, filterObservation;
    private List<MaterialButton> filterButtons;
    private MaterialButton activeFilterButton;

    // Implementation of Fragment lifecycle methods
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_survival_tips, container, false);
    }

    // Populate views with data once the view is created
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        setupTips();
        setupRecyclerView();
        setupFilterButtons();
        setupBackButton();
    }

    // Initialize UI components
    private void initializeViews(View view) {
        tipsRecyclerView = view.findViewById(R.id.tips_recycler_view);
        backButton = view.findViewById(R.id.back_button);

        // Initialize filter buttons
        filterAll = view.findViewById(R.id.filter_all);
        filterStealth = view.findViewById(R.id.filter_stealth);
        filterPuzzle = view.findViewById(R.id.filter_puzzle);
        filterMovement = view.findViewById(R.id.filter_movement);
        filterTiming = view.findViewById(R.id.filter_timing);
        filterObservation = view.findViewById(R.id.filter_observation);

        // Create list for easier management
        filterButtons = new ArrayList<>();
        filterButtons.add(filterAll);
        filterButtons.add(filterStealth);
        filterButtons.add(filterPuzzle);
        filterButtons.add(filterMovement);
        filterButtons.add(filterTiming);
        filterButtons.add(filterObservation);

        // Set "ALL" as active by default
        activeFilterButton = filterAll;
    }

    // Setup tip data and adapter
    private void setupTips() {
        tipManager = new TipManager();
        tipAdapter = new TipAdapter(tipManager.getAllTips());
    }

    // Configure RecyclerView
    private void setupRecyclerView() {
        tipsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        tipsRecyclerView.setAdapter(tipAdapter);
    }

    // Setup filter button click listeners
    private void setupFilterButtons() {
        filterAll.setOnClickListener(v -> {
            setActiveFilter(filterAll);
            tipAdapter.showAllTips();
        });

        filterStealth.setOnClickListener(v -> {
            setActiveFilter(filterStealth);
            tipAdapter.filterByCategory(TipCategory.STEALTH);
        });

        filterPuzzle.setOnClickListener(v -> {
            setActiveFilter(filterPuzzle);
            tipAdapter.filterByCategory(TipCategory.PUZZLE);
        });

        filterMovement.setOnClickListener(v -> {
            setActiveFilter(filterMovement);
            tipAdapter.filterByCategory(TipCategory.MOVEMENT);
        });

        filterTiming.setOnClickListener(v -> {
            setActiveFilter(filterTiming);
            tipAdapter.filterByCategory(TipCategory.TIMING);
        });

        filterObservation.setOnClickListener(v -> {
            setActiveFilter(filterObservation);
            tipAdapter.filterByCategory(TipCategory.OBSERVATION);
        });
    }

    // Update button styles to reflect active filter
    private void setActiveFilter(MaterialButton selectedButton) {
        // Reset all buttons to inactive state
        for (MaterialButton button : filterButtons) {
            button.setTextColor(getResources().getColor(R.color.on_bg_sci_fi_secondary, null));
            button.setBackgroundTintList(getResources().getColorStateList(android.R.color.transparent, null));
            button.setStrokeColor(getResources().getColorStateList(R.color.on_bg_sci_fi_secondary, null));
        }

        // Set selected button to active state
        selectedButton.setTextColor(getResources().getColor(R.color.primary_sci_fi, null));
        selectedButton.setBackgroundTintList(getResources().getColorStateList(R.color.overlay_surface, null));
        selectedButton.setStrokeColor(getResources().getColorStateList(R.color.primary_sci_fi, null));

        activeFilterButton = selectedButton;
    }

    // Setup back button navigation
    private void setupBackButton() {
        backButton.setOnClickListener(v ->
            Navigation.findNavController(v).navigateUp()
        );
    }
}
