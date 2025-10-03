package com.billeldamouche.trojangalactic.ui.enemies;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.enemies.Enemy;
import com.billeldamouche.trojangalactic.enemies.EnemyManager;
import com.google.android.material.button.MaterialButton;

public class EnemyDetailFragment extends Fragment {
    private static final String ARG_ENEMY_NAME = "enemy_name";

    private ImageView enemyIcon;
    private TextView enemyName;
    private TextView enemyDescription;
    private TextView threatLevel;
    private TextView detectionMethod;
    private TextView counterStrategy;
    private TextView weaknesses;
    private MaterialButton backButton;

    private Enemy enemy;

    // Factory method to create a new instance of this fragment using the provided parameters.
    public static EnemyDetailFragment newInstance(String enemyName) {
        EnemyDetailFragment fragment = new EnemyDetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_ENEMY_NAME, enemyName);
        fragment.setArguments(args);
        return fragment;
    }

    // Implementation of Fragment lifecycle methods
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_enemy_detail, container, false);
    }

    // Populate views with enemy data once the view is created
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        loadEnemyData();
        setupBackButton();
    }

    // Initialize UI components
    private void initializeViews(View view) {
        enemyIcon = view.findViewById(R.id.enemy_detail_icon);
        enemyName = view.findViewById(R.id.enemy_detail_name);
        enemyDescription = view.findViewById(R.id.enemy_detail_description);
        threatLevel = view.findViewById(R.id.enemy_detail_threat_level);
        detectionMethod = view.findViewById(R.id.enemy_detail_detection);
        counterStrategy = view.findViewById(R.id.enemy_detail_counter_strategy);
        weaknesses = view.findViewById(R.id.enemy_detail_weaknesses);
        backButton = view.findViewById(R.id.back_button);
    }

    // Load enemy data based on the provided enemy name argument
    private void loadEnemyData() {
        if (getArguments() != null) {
            String enemyName = getArguments().getString(ARG_ENEMY_NAME);
            EnemyManager enemyManager = new EnemyManager();
            enemy = enemyManager.getEnemyByName(enemyName);

            if (enemy != null) {
                populateViews();
            }
        }
    }

    // Populate the views with the enemy's details
    private void populateViews() {
        enemyIcon.setImageResource(enemy.getIconResource());
        enemyName.setText(enemy.getName());
        enemyDescription.setText(enemy.getDescription());
        threatLevel.setText("THREAT LEVEL: " + enemy.getThreatLevelDescription());
        detectionMethod.setText("DETECTION: " + enemy.getDetectionMethod());
        counterStrategy.setText("COUNTER STRATEGY: " + enemy.getCounterStrategy());

        // Format weaknesses
        String[] enemyWeaknesses = enemy.getWeaknesses();
        if (enemyWeaknesses.length > 0) {
            StringBuilder weaknessText = new StringBuilder("WEAKNESSES:\n");
            for (int i = 0; i < enemyWeaknesses.length; i++) {
                weaknessText.append("• ").append(enemyWeaknesses[i]);
                if (i < enemyWeaknesses.length - 1) {
                    weaknessText.append("\n");
                }
            }
            weaknesses.setText(weaknessText.toString());
        } else {
            weaknesses.setText("WEAKNESSES: Unknown");
        }
    }

    // Setup back button navigation
    private void setupBackButton() {
        backButton.setOnClickListener(v ->
            Navigation.findNavController(v).navigateUp()
        );
    }
}
