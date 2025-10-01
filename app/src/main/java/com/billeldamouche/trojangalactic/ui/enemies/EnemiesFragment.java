package com.billeldamouche.trojangalactic.ui.enemies;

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
import com.billeldamouche.trojangalactic.enemies.Enemy;
import com.billeldamouche.trojangalactic.enemies.EnemyManager;
import com.google.android.material.button.MaterialButton;

public class EnemiesFragment extends Fragment implements EnemyAdapter.OnEnemyClickListener {
    private RecyclerView enemiesRecyclerView;
    private EnemyAdapter enemyAdapter;
    private EnemyManager enemyManager;
    private MaterialButton backButton;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_enemies, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        setupEnemies();
        setupRecyclerView();
        setupBackButton();
    }

    private void initializeViews(View view) {
        enemiesRecyclerView = view.findViewById(R.id.enemies_recycler_view);
        backButton = view.findViewById(R.id.back_button);
    }

    private void setupEnemies() {
        enemyManager = new EnemyManager();
        enemyAdapter = new EnemyAdapter(enemyManager.getAllEnemies());
        enemyAdapter.setOnEnemyClickListener(this);
    }

    private void setupRecyclerView() {
        enemiesRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        enemiesRecyclerView.setAdapter(enemyAdapter);
    }

    private void setupBackButton() {
        backButton.setOnClickListener(v ->
            Navigation.findNavController(v).navigateUp()
        );
    }

    @Override
    public void onEnemyClick(Enemy enemy) {
        Bundle args = new Bundle();
        args.putString("enemy_name", enemy.getName());
        Navigation.findNavController(requireView())
                .navigate(R.id.action_enemiesFragment_to_enemyDetailFragment, args);
    }
}
